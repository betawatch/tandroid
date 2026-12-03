// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class l5f {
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

    public static pga b(Set set, uo8 uo8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof pga)) {
                return new qga(set2, uo8Var);
            }
            pga pgaVar = (pga) set2;
            uo8 uo8Var2 = pgaVar.b;
            uo8Var2.getClass();
            return new qga((SortedSet) pgaVar.a, new vo8(Arrays.asList(uo8Var2, uo8Var)));
        }
        if (!(set instanceof pga)) {
            set.getClass();
            return new pga(set, uo8Var);
        }
        pga pgaVar2 = (pga) set;
        uo8 uo8Var3 = pgaVar2.b;
        uo8Var3.getClass();
        return new pga(pgaVar2.a, new vo8(Arrays.asList(uo8Var3, uo8Var)));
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

    public static oga d(us5 us5Var, us5 us5Var2) {
        v2f.l(us5Var, "set1");
        v2f.l(us5Var2, "set2");
        return new oga(us5Var, us5Var2);
    }
}
