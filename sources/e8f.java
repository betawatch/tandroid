// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class e8f {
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

    public static dja b(Set set, qr8 qr8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof dja)) {
                return new eja(set2, qr8Var);
            }
            dja djaVar = (dja) set2;
            qr8 qr8Var2 = djaVar.b;
            qr8Var2.getClass();
            return new eja((SortedSet) djaVar.a, new rr8(Arrays.asList(qr8Var2, qr8Var)));
        }
        if (!(set instanceof dja)) {
            set.getClass();
            return new dja(set, qr8Var);
        }
        dja djaVar2 = (dja) set;
        qr8 qr8Var3 = djaVar2.b;
        qr8Var3.getClass();
        return new dja(djaVar2.a, new rr8(Arrays.asList(qr8Var3, qr8Var)));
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

    public static cja d(ou5 ou5Var, ou5 ou5Var2) {
        p5f.l(ou5Var, "set1");
        p5f.l(ou5Var2, "set2");
        return new cja(ou5Var, ou5Var2);
    }
}
