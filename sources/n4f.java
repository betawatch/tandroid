// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class n4f {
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

    public static aga b(Set set, fo8 fo8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof aga)) {
                return new bga(set2, fo8Var);
            }
            aga agaVar = (aga) set2;
            fo8 fo8Var2 = agaVar.b;
            fo8Var2.getClass();
            return new bga((SortedSet) agaVar.a, new go8(Arrays.asList(fo8Var2, fo8Var)));
        }
        if (!(set instanceof aga)) {
            set.getClass();
            return new aga(set, fo8Var);
        }
        aga agaVar2 = (aga) set;
        fo8 fo8Var3 = agaVar2.b;
        fo8Var3.getClass();
        return new aga(agaVar2.a, new go8(Arrays.asList(fo8Var3, fo8Var)));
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

    public static zfa d(bs5 bs5Var, bs5 bs5Var2) {
        x1f.l(bs5Var, "set1");
        x1f.l(bs5Var2, "set2");
        return new zfa(bs5Var, bs5Var2);
    }
}
