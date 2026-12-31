// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class d9i {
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

    public static tea b(Set set, xo8 xo8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof tea)) {
                return new uea(set2, xo8Var);
            }
            tea teaVar = (tea) set2;
            xo8 xo8Var2 = teaVar.b;
            xo8Var2.getClass();
            return new uea((SortedSet) teaVar.a, new yo8(Arrays.asList(xo8Var2, xo8Var)));
        }
        if (!(set instanceof tea)) {
            set.getClass();
            return new tea(set, xo8Var);
        }
        tea teaVar2 = (tea) set;
        xo8 xo8Var3 = teaVar2.b;
        xo8Var3.getClass();
        return new tea(teaVar2.a, new yo8(Arrays.asList(xo8Var3, xo8Var)));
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

    public static sea d(hs5 hs5Var, hs5 hs5Var2) {
        a7i.l(hs5Var, "set1");
        a7i.l(hs5Var2, "set2");
        return new sea(hs5Var, hs5Var2, (byte) 0);
    }
}
