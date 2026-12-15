// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class baf {
    public static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static kka b(Set set, ks8 ks8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof kka)) {
                return new lka(set2, ks8Var);
            }
            kka kkaVar = (kka) set2;
            ks8 ks8Var2 = kkaVar.b;
            ks8Var2.getClass();
            return new lka((SortedSet) kkaVar.a, new ls8(Arrays.asList(ks8Var2, ks8Var)));
        }
        if (!(set instanceof kka)) {
            set.getClass();
            return new kka(set, ks8Var);
        }
        kka kkaVar2 = (kka) set;
        ks8 ks8Var3 = kkaVar2.b;
        ks8Var3.getClass();
        return new kka(kkaVar2.a, new ls8(Arrays.asList(ks8Var3, ks8Var)));
    }

    public static int c(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static jka d(lv5 lv5Var, lv5 lv5Var2) {
        m7f.l(lv5Var, "set1");
        m7f.l(lv5Var2, "set2");
        return new jka(lv5Var, lv5Var2);
    }
}
