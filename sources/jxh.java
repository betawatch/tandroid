// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class jxh {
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

    public static jja b(Set set, cs8 cs8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof jja)) {
                return new kja(set2, cs8Var);
            }
            jja jjaVar = (jja) set2;
            cs8 cs8Var2 = jjaVar.b;
            cs8Var2.getClass();
            return new kja((SortedSet) jjaVar.a, new ds8(Arrays.asList(cs8Var2, cs8Var)));
        }
        if (!(set instanceof jja)) {
            set.getClass();
            return new jja(set, cs8Var);
        }
        jja jjaVar2 = (jja) set;
        cs8 cs8Var3 = jjaVar2.b;
        cs8Var3.getClass();
        return new jja(jjaVar2.a, new ds8(Arrays.asList(cs8Var3, cs8Var)));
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

    public static ija d(pv5 pv5Var, pv5 pv5Var2) {
        evh.l(pv5Var, "set1");
        evh.l(pv5Var2, "set2");
        return new ija(pv5Var, pv5Var2, (byte) 0);
    }
}
