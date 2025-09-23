import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args){
        String name;
        int age;
        float height;
        float weight;
        int jerseyNumber;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.print("Enter your age: ");
        age = input.nextInt();

        System.out.print("Enter your height: ");
        height = input.nextFloat();

        System.out.print("Enter your weight: ");
        weight= input.nextFloat();

        System.out.print("Enter your jersey number: ");
        jerseyNumber = input.nextInt();


        final double pound = 0.45359237;
        final int meter = 100;

        double newWeight = weight * pound;
        double newHeight = (height * meter);

        int newWeightCast = (int) newHeight;

        String category;
        if (age < 20)
            category = ("Rising Star");
        else if (age <= 30)
            category = ("Prime Player");
        else
            category = ("Veteran");

        String position;
        switch (jerseyNumber) {
            case 1: position = "Goalkeeper";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                position = "Defender";
                break;
            case 6:
            case 8:
                position = "Midfielder";
                break;
            case 7:
            case 11:
                position = "Winger";
                break;
            case 9:
                position = "Striker";
                break;
            case 10:
                position = "Playmaker";
                break;
            default:
                position = "Player position not known";
        }

        boolean isAttacker = (jerseyNumber == 7 || jerseyNumber == 9 || jerseyNumber == 10 || jerseyNumber == 11);

        boolean isEligible = (age >= 18 && age <= 35 && newWeightCast < 90);


        String lineupDecision;
        if (category.equals("Prime Player"))
            if (newWeightCast < 80)
                lineupDecision = ("Status: Starting Lineup");
            else
                lineupDecision = ("Status: Bench");

        else
            lineupDecision = ("Status: Bench");



        String finalDecision = isEligible ? "Play" : "Rest";






        System.out.println("Player Report");
        System.out.println("Player Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height+"cm");
        System.out.println("Weight: " + weight+"kg");
        System.out.println("Jersey Number: " + jerseyNumber);
        System.out.println("Position: " + position);
        System.out.println("Attacker Jersey: " + (isEligible ? "Yes" : "No"));
        System.out.println("Eligibility: " +  (isEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Lineup Decision: " + lineupDecision);
        System.out.println("Final Decision: " + finalDecision);


        System.out.println("Unwanted Fall Through");
        switch (jerseyNumber) {
            case 1: System.out.println("Position: Goalkeeper");

            case 2:
            case 5:
                System.out.println("Position: Defender");

            case 6:
            case 8:
                System.out.println("Position: Midfielder");

            case 7:
            case 11:
                System.out.println("Position: Winger");

            case 9:
                System.out.println("Position: Striker");

            case 10:
                System.out.println("Position: Playmaker");

            default:
                System.out.println("Player position not known f");
        }


    }
}
