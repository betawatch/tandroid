// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class o1f {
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

    public static qda b(Set set, rl8 rl8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof qda)) {
                return new rda(set2, rl8Var);
            }
            qda qdaVar = (qda) set2;
            rl8 rl8Var2 = qdaVar.b;
            rl8Var2.getClass();
            return new rda((SortedSet) qdaVar.a, new sl8(Arrays.asList(rl8Var2, rl8Var)));
        }
        if (!(set instanceof qda)) {
            set.getClass();
            return new qda(set, rl8Var);
        }
        qda qdaVar2 = (qda) set;
        rl8 rl8Var3 = qdaVar2.b;
        rl8Var3.getClass();
        return new qda(qdaVar2.a, new sl8(Arrays.asList(rl8Var3, rl8Var)));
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

    public static pda d(aq5 aq5Var, aq5 aq5Var2) {
        yye.l(aq5Var, "set1");
        yye.l(aq5Var2, "set2");
        return new pda(aq5Var, aq5Var2);
    }
}
