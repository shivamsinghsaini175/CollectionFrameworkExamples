import java.util.*;

public class Main {

    public static void main(String[] args) {


        List<String> st = new ArrayList<>();


        st.add("shivam");
        st.add("udhav");


        Iterator<String> it = st.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        HashSet<Integer> hashint = new HashSet<>();

        hashint.add(12);
        hashint.add(22);
        hashint.add(32);
        hashint.add(42);
        hashint.add(12);

        hashint.add(32);
        hashint.add(22);
        hashint.add(62);
        hashint.add(11);


        Iterator<Integer> intit = hashint.iterator();

        while (intit.hasNext()) {
            System.out.println(intit.next());
        }


        ArrayDeque<String> dq = new ArrayDeque<>();

        dq.add("First");

        dq.addLast("Second");

        dq.addFirst("Zero");

        System.out.println(dq);


        HashMap<Integer, String> Student = new HashMap<>();

        Student.put(101, "Shivam");
        Student.put(102, "UDHAV");
        Student.put(103, "SUNIL");
        Student.put(104, "ARYAN");
        Student.put(105, "BATMAN");

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(30);

        pq.add(10);

        pq.add(20);

        while (!pq.isEmpty()) {

            System.out.println(pq.poll());

            LinkedList<String> tasks = new LinkedList<>();

            tasks.add("Write report");

            tasks.add("Email client");

            tasks.addFirst("Attend meeting");

            System.out.println(tasks);
            System.out.println(Student);


            for (Map.Entry<Integer, String> entity : Student.entrySet()) {
                System.out.println(entity.getKey() + " and " + entity.getValue());
            }


        }
    }
}
