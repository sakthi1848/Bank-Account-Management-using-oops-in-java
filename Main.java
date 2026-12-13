import java.util.Scanner;

abstract class BankAccount {

    private final String accountNumber;
    private final String accountHolderName;
    private double balance;
    private final String accountType;

    public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = Math.max(0.0, balance);
        this.accountType = accountType;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void subtractBalance(double amount) {
        balance -= amount;
    }

    public void displayAccountDetails() {
        System.out.println("Account Details:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.printf("Balance: $%.2f%n", balance);
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
        super(accountNumber, accountHolderName, balance, accountType);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            addBalance(amount);
            System.out.printf("Deposit Successful. Updated Balance: $%.2f%n", getBalance());
        } else {
            System.out.println("Invalid Transaction: Deposit amount must be positive.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            subtractBalance(amount);
            System.out.printf("Withdrawal Successful. Updated Balance: $%.2f%n", getBalance());
        } else {
            System.out.println("Invalid Transaction: Insufficient funds or invalid amount.");
        }
    }
}

public class Main {

    private static double readValidDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid numeric value.");
            }
        }
    }

    private static String readNonEmptyLine(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String accNo = readNonEmptyLine(sc, "Enter the account number:");
        String name = readNonEmptyLine(sc, "Enter the account holder's name:");

        double balance;
        while (true) {
            balance = readValidDouble(sc, "Enter the initial balance:");
            if (balance >= 0) {
                break;
            }
            System.out.println("Initial balance cannot be negative.");
        }

        String type = readNonEmptyLine(sc, "Enter the account type:");

        BankAccount account = new SavingsAccount(accNo, name, balance, type);
        account.displayAccountDetails();

        double depositAmount = readValidDouble(sc, "Enter deposit amount:");
        account.deposit(depositAmount);

        double withdrawAmount = readValidDouble(sc, "Enter withdrawal amount:");
        account.withdraw(withdrawAmount);

        account.displayAccountDetails();
        sc.close();
    }
}
