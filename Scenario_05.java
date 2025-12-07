import java.util.Scanner;

/**
 * Write a description of class Scenario_05 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scenario_05
{
     public static void main(String[] args)
    {

        Scanner scan = new Scanner(System.in);

        double processingFeeRate = 0.005; // 0.5% fee

        System.out.println("---- NIB Fixed Deposit Calculator ----");

        char choice = 'y';

        while (choice == 'y' || choice == 'Y') {

            System.out.print("Enter deposit amount (min Rs. 1000): ");
            double P = scan.nextDouble();
            if (P < 1000) {
                System.out.println("Minimum deposit is Rs. 1000.");
                continue;
            }

            System.out.print("Enter duration in years (max 5 years): ");
            int years = scan.nextInt();
            if (years > 5 || years <= 0) {
                System.out.println("Duration must be between 1 to 5 years.");
                continue;
            }

            System.out.print("Enter annual interest rate (8–12%): ");
            double annualRate = scan.nextDouble();
            if (annualRate < 8 || annualRate > 12) {
                System.out.println("Rate must be between 8% and 12%.");
                continue;
            }

            // Step 1: Convert to monthly rate
            double monthlyRate = (annualRate / 100.0) / 12.0;

            // Step 2: Convert years to months
            int months = years * 12;

            // Step 3: Monthly compound interest formula
            double A = P * Math.pow(1 + monthlyRate, months);

            // Step 4: Processing fee (0.5%)
            double fee = A * processingFeeRate;

            // Step 5: Final amount after fee
            double finalAmount = A - fee;

            System.out.println("\n---- Result ----");
            System.out.println("Principal (P): Rs. " + P);
            System.out.println("Annual Rate: " + annualRate + "%");
            System.out.println("Duration: " + years + " years (" + months + " months)");
            System.out.println("Maturity Amount (before fee): Rs. " + String.format("%.2f", A));
            System.out.println("Processing Fee (0.5%): Rs. " + String.format("%.2f", fee));
            System.out.println("Final Amount Received: Rs. " + String.format("%.2f", finalAmount));

            System.out.print("\nDo you want to calculate again? (y/n): ");
            choice = scan.next().charAt(0);
        }
         System.out.println("\nThank you for using NIB FD Calculator!");
    }
}
