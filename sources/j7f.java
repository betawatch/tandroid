// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class j7f {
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

    public static iia b(Set set, lq8 lq8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof iia)) {
                return new jia(set2, lq8Var);
            }
            iia iiaVar = (iia) set2;
            lq8 lq8Var2 = iiaVar.b;
            lq8Var2.getClass();
            return new jia((SortedSet) iiaVar.a, new mq8(Arrays.asList(lq8Var2, lq8Var)));
        }
        if (!(set instanceof iia)) {
            set.getClass();
            return new iia(set, lq8Var);
        }
        iia iiaVar2 = (iia) set;
        lq8 lq8Var3 = iiaVar2.b;
        lq8Var3.getClass();
        return new iia(iiaVar2.a, new mq8(Arrays.asList(lq8Var3, lq8Var)));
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

    public static hia d(kt5 kt5Var, kt5 kt5Var2) {
        u4f.l(kt5Var, "set1");
        u4f.l(kt5Var2, "set2");
        return new hia(kt5Var, kt5Var2);
    }
}
