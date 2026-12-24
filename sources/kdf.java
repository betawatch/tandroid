// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class kdf {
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

    public static jma b(Set set, cu8 cu8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof jma)) {
                return new kma(set2, cu8Var);
            }
            jma jmaVar = (jma) set2;
            cu8 cu8Var2 = jmaVar.b;
            cu8Var2.getClass();
            return new kma((SortedSet) jmaVar.a, new du8(Arrays.asList(cu8Var2, cu8Var)));
        }
        if (!(set instanceof jma)) {
            set.getClass();
            return new jma(set, cu8Var);
        }
        jma jmaVar2 = (jma) set;
        cu8 cu8Var3 = jmaVar2.b;
        cu8Var3.getClass();
        return new jma(jmaVar2.a, new du8(Arrays.asList(cu8Var3, cu8Var)));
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

    public static ima d(xv5 xv5Var, xv5 xv5Var2) {
        vaf.l(xv5Var, "set1");
        vaf.l(xv5Var2, "set2");
        return new ima(xv5Var, xv5Var2);
    }
}
