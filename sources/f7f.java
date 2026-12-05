// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class f7f {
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

    public static xha b(Set set, eq8 eq8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof xha)) {
                return new yha(set2, eq8Var);
            }
            xha xhaVar = (xha) set2;
            eq8 eq8Var2 = xhaVar.b;
            eq8Var2.getClass();
            return new yha((SortedSet) xhaVar.a, new fq8(Arrays.asList(eq8Var2, eq8Var)));
        }
        if (!(set instanceof xha)) {
            set.getClass();
            return new xha(set, eq8Var);
        }
        xha xhaVar2 = (xha) set;
        eq8 eq8Var3 = xhaVar2.b;
        eq8Var3.getClass();
        return new xha(xhaVar2.a, new fq8(Arrays.asList(eq8Var3, eq8Var)));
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

    public static wha d(dt5 dt5Var, dt5 dt5Var2) {
        q4f.l(dt5Var, "set1");
        q4f.l(dt5Var2, "set2");
        return new wha(dt5Var, dt5Var2);
    }
}
