// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class u6h {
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

    public static tta b(Set set, n09 n09Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof tta)) {
                return new uta(set2, n09Var);
            }
            tta ttaVar = (tta) set2;
            n09 n09Var2 = ttaVar.b;
            n09Var2.getClass();
            return new uta((SortedSet) ttaVar.a, new o09(Arrays.asList(n09Var2, n09Var)));
        }
        if (!(set instanceof tta)) {
            set.getClass();
            return new tta(set, n09Var);
        }
        tta ttaVar2 = (tta) set;
        n09 n09Var3 = ttaVar2.b;
        n09Var3.getClass();
        return new tta(ttaVar2.a, new o09(Arrays.asList(n09Var3, n09Var)));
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

    public static sta d(f16 f16Var, f16 f16Var2) {
        i4h.l(f16Var, "set1");
        i4h.l(f16Var2, "set2");
        return new sta(f16Var, f16Var2, (byte) 0);
    }
}
