// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class p9f {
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

    public static gka b(Set set, gs8 gs8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof gka)) {
                return new hka(set2, gs8Var);
            }
            gka gkaVar = (gka) set2;
            gs8 gs8Var2 = gkaVar.b;
            gs8Var2.getClass();
            return new hka((SortedSet) gkaVar.a, new hs8(Arrays.asList(gs8Var2, gs8Var)));
        }
        if (!(set instanceof gka)) {
            set.getClass();
            return new gka(set, gs8Var);
        }
        gka gkaVar2 = (gka) set;
        gs8 gs8Var3 = gkaVar2.b;
        gs8Var3.getClass();
        return new gka(gkaVar2.a, new hs8(Arrays.asList(gs8Var3, gs8Var)));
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

    public static fka d(iv5 iv5Var, iv5 iv5Var2) {
        a7f.l(iv5Var, "set1");
        a7f.l(iv5Var2, "set2");
        return new fka(iv5Var, iv5Var2);
    }
}
