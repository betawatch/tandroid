// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class daf {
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

    public static mka b(Set set, ms8 ms8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof mka)) {
                return new nka(set2, ms8Var);
            }
            mka mkaVar = (mka) set2;
            ms8 ms8Var2 = mkaVar.b;
            ms8Var2.getClass();
            return new nka((SortedSet) mkaVar.a, new ns8(Arrays.asList(ms8Var2, ms8Var)));
        }
        if (!(set instanceof mka)) {
            set.getClass();
            return new mka(set, ms8Var);
        }
        mka mkaVar2 = (mka) set;
        ms8 ms8Var3 = mkaVar2.b;
        ms8Var3.getClass();
        return new mka(mkaVar2.a, new ns8(Arrays.asList(ms8Var3, ms8Var)));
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

    public static lka d(nv5 nv5Var, nv5 nv5Var2) {
        o7f.l(nv5Var, "set1");
        o7f.l(nv5Var2, "set2");
        return new lka(nv5Var, nv5Var2);
    }
}
