public class CoffeeMachine2 {
    private static int count = 0;
    private String type;
    private int amount;

    public CoffeeMachine2(String type) {
        this.type = type;
        this.amount = 0;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        if (amount >= 0 && amount <= 10) {
            this.amount = amount;
        }
    }

    public void increment() {
        if (amount < 10) {
            amount++;
        }
    }

    public void serve() {
        if (amount > 0) {
            amount--;
            System.out.println("Ο καφές είναι έτοιμος!");
        } else {
            System.out.println("Η μηχανή είναι άδεια.");
        }
    }

    public static void main(String[] args) {
        CoffeeMachine2 machine = new CoffeeMachine2("Espresso");

        machine.increment();
        machine.increment();
        machine.setAmount(5);
        System.out.println("Ποσότητα: " + machine.getAmount());

        machine.serve();
        System.out.println("Ποσότητα: " + machine.getAmount());

        System.out.println("Πλήθος μηχανών: " + CoffeeMachine2.getCount());
    }
}
