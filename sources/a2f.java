// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class a2f {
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

    public static wda b(Set set, bm8 bm8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof wda)) {
                return new xda(set2, bm8Var);
            }
            wda wdaVar = (wda) set2;
            bm8 bm8Var2 = wdaVar.b;
            bm8Var2.getClass();
            return new xda((SortedSet) wdaVar.a, new cm8(Arrays.asList(bm8Var2, bm8Var)));
        }
        if (!(set instanceof wda)) {
            set.getClass();
            return new wda(set, bm8Var);
        }
        wda wdaVar2 = (wda) set;
        bm8 bm8Var3 = wdaVar2.b;
        bm8Var3.getClass();
        return new wda(wdaVar2.a, new cm8(Arrays.asList(bm8Var3, bm8Var)));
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

    public static vda d(wq5 wq5Var, wq5 wq5Var2) {
        kze.l(wq5Var, "set1");
        kze.l(wq5Var2, "set2");
        return new vda(wq5Var, wq5Var2);
    }
}
