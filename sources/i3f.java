// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class i3f {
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

    public static wea b(Set set, an8 an8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof wea)) {
                return new xea(set2, an8Var);
            }
            wea weaVar = (wea) set2;
            an8 an8Var2 = weaVar.b;
            an8Var2.getClass();
            return new xea((SortedSet) weaVar.a, new bn8(Arrays.asList(an8Var2, an8Var)));
        }
        if (!(set instanceof wea)) {
            set.getClass();
            return new wea(set, an8Var);
        }
        wea weaVar2 = (wea) set;
        an8 an8Var3 = weaVar2.b;
        an8Var3.getClass();
        return new wea(weaVar2.a, new bn8(Arrays.asList(an8Var3, an8Var)));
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

    public static vea d(er5 er5Var, er5 er5Var2) {
        u0f.l(er5Var, "set1");
        u0f.l(er5Var2, "set2");
        return new vea(er5Var, er5Var2);
    }
}
