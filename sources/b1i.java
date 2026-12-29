// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class b1i {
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

    public static ela b(Set set, ut8 ut8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof ela)) {
                return new fla(set2, ut8Var);
            }
            ela elaVar = (ela) set2;
            ut8 ut8Var2 = elaVar.b;
            ut8Var2.getClass();
            return new fla((SortedSet) elaVar.a, new vt8(Arrays.asList(ut8Var2, ut8Var)));
        }
        if (!(set instanceof ela)) {
            set.getClass();
            return new ela(set, ut8Var);
        }
        ela elaVar2 = (ela) set;
        ut8 ut8Var3 = elaVar2.b;
        ut8Var3.getClass();
        return new ela(elaVar2.a, new vt8(Arrays.asList(ut8Var3, ut8Var)));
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

    public static dla d(rv5 rv5Var, rv5 rv5Var2) {
        wyh.l(rv5Var, "set1");
        wyh.l(rv5Var2, "set2");
        return new dla(rv5Var, rv5Var2, (byte) 0);
    }
}
