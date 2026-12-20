import java.util.Comparator;

// A class that defines a comparator to compare any 2 objects of the generic type 
// E based on their natural ordering. The compareTo method of the type E is used 
// for comparison assuming that the type E implements the Comparable interface. 
public class DefaultComparator<E> implements Comparator<E> {
   @SuppressWarnings("unchecked") // to suppress the unchecked cast warning
   @Override // implements the compare method in the Comparator interface
   public int compare(E a, E b) {
      // return the result of the compareTo method for two instances (a and b)
      // of the Comparable type E
      // (note: this statement throws a ClassCastException for any type E that
      // does not implement the Comparable interface)
      return ((Comparable<E>) a).compareTo(b);
   }
}