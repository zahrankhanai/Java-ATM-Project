import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance, amount;
        int choice;

        balance = 10000;

        System.out.println("WELCOME TO ATM");

        int pin = 1234;
        int cpin = 1234;
        int attempts = 0;

        //     System.out.println("ENTER PIN");
        // pin = sc.nextInt();
        // System.out.println("ENTER CONFIRM PIN");
        // cpin = sc.nextInt();
        // int attempts = 0;

        do {
            System.out.println("ENTER PIN:");
            pin = sc.nextInt();

            System.out.println("ENTER CONFIRM PIN:");
            cpin = sc.nextInt();

            if (pin != cpin) {
                System.out.println("WRONG PIN! TRY AGAIN");
                attempts++;
                System.out.println("REMAINING ATTEMPTS: " + (3 - attempts));
            } else {
                System.out.println("LOGIN SUCCESSFULLY! WELCOME TO ATM");
                break; // PIN correct, loop se bahar
            }

        } while (attempts < 3);

        if (pin != cpin) {
            System.out.println("TOO MANY WRONG ATTEMPTS. ATM BLOCKED.");
            sc.close();
            return; // program exit
        }

        //     while (pin != cpin) {
        //         System.out.println("WRONG PIN PLZ TRY AGAIN");
        //         System.out.println("ENTER PIN");
        // pin = sc.nextInt();
        // System.out.println("ENTER CONFIRM PIN");
        // cpin = sc.nextInt();
        //         }
        //     System.out.println("WELCOME TO ATM");

        do {

            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("YOUR CURRENT BALANCE IS: " + balance);
                    break;

                case 2:

                    System.out.println("ENTER AMOUNT TO DEPOSIT:");
                    amount = sc.nextDouble();

                    if (amount > 0) {

                        balance = balance + amount;

                        System.out.println("AMOUNT DEPOSITED SUCCESSFULLY!");
                        System.out.println("YOUR CURRENT BALANCE IS: " + balance);

                    } else {

                        System.out.println("INVALID AMOUNT!");
                    }

                    break;

                case 3:

                    System.out.println("ENTER AMOUNT TO WITHDRAW:");
                    amount = sc.nextDouble();

                    if (amount <= 0) {

                        System.out.println("INVALID AMOUNT!");

                    } else if (amount <= balance) {

                        balance = balance - amount;

                        System.out.println("AMOUNT WITHDRAWN SUCCESSFULLY!");
                        System.out.println("YOUR CURRENT BALANCE IS: " + balance);

                    } else {

                        System.out.println("INSUFFICIENT BALANCE");
                    }

                    break;

                case 4:

                    System.out.println("THANK YOU FOR USING ATM");
                    break;

                default:

                    System.out.println("INVALID OPTION!");

            }

        } while (choice != 4);

        sc.close();
    }
}