// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class inf {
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

    public static aua b(Set set, q09 q09Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof aua)) {
                return new bua(set2, q09Var);
            }
            aua auaVar = (aua) set2;
            q09 q09Var2 = auaVar.b;
            q09Var2.getClass();
            return new bua((SortedSet) auaVar.a, new r09(Arrays.asList(q09Var2, q09Var)));
        }
        if (!(set instanceof aua)) {
            set.getClass();
            return new aua(set, q09Var);
        }
        aua auaVar2 = (aua) set;
        q09 q09Var3 = auaVar2.b;
        q09Var3.getClass();
        return new aua(auaVar2.a, new r09(Arrays.asList(q09Var3, q09Var)));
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

    public static zta d(n16 n16Var, n16 n16Var2) {
        alf.l(n16Var, "set1");
        alf.l(n16Var2, "set2");
        return new zta(n16Var, n16Var2, (byte) 0);
    }
}
