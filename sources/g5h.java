// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class g5h {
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

    public static tsa b(Set set, nz8 nz8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof tsa)) {
                return new usa(set2, nz8Var);
            }
            tsa tsaVar = (tsa) set2;
            nz8 nz8Var2 = tsaVar.b;
            nz8Var2.getClass();
            return new usa((SortedSet) tsaVar.a, new oz8(Arrays.asList(nz8Var2, nz8Var)));
        }
        if (!(set instanceof tsa)) {
            set.getClass();
            return new tsa(set, nz8Var);
        }
        tsa tsaVar2 = (tsa) set;
        nz8 nz8Var3 = tsaVar2.b;
        nz8Var3.getClass();
        return new tsa(tsaVar2.a, new oz8(Arrays.asList(nz8Var3, nz8Var)));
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

    public static ssa d(d16 d16Var, d16 d16Var2) {
        v2h.l(d16Var, "set1");
        v2h.l(d16Var2, "set2");
        return new ssa(d16Var, d16Var2, (byte) 0);
    }
}
