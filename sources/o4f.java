// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class o4f {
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

    public static bga b(Set set, go8 go8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof bga)) {
                return new cga(set2, go8Var);
            }
            bga bgaVar = (bga) set2;
            go8 go8Var2 = bgaVar.b;
            go8Var2.getClass();
            return new cga((SortedSet) bgaVar.a, new ho8(Arrays.asList(go8Var2, go8Var)));
        }
        if (!(set instanceof bga)) {
            set.getClass();
            return new bga(set, go8Var);
        }
        bga bgaVar2 = (bga) set;
        go8 go8Var3 = bgaVar2.b;
        go8Var3.getClass();
        return new bga(bgaVar2.a, new ho8(Arrays.asList(go8Var3, go8Var)));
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

    public static aga d(as5 as5Var, as5 as5Var2) {
        y1f.l(as5Var, "set1");
        y1f.l(as5Var2, "set2");
        return new aga(as5Var, as5Var2);
    }
}
