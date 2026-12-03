// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class l5f {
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

    public static qga b(Set set, vo8 vo8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof qga)) {
                return new rga(set2, vo8Var);
            }
            qga qgaVar = (qga) set2;
            vo8 vo8Var2 = qgaVar.b;
            vo8Var2.getClass();
            return new rga((SortedSet) qgaVar.a, new wo8(Arrays.asList(vo8Var2, vo8Var)));
        }
        if (!(set instanceof qga)) {
            set.getClass();
            return new qga(set, vo8Var);
        }
        qga qgaVar2 = (qga) set;
        vo8 vo8Var3 = qgaVar2.b;
        vo8Var3.getClass();
        return new qga(qgaVar2.a, new wo8(Arrays.asList(vo8Var3, vo8Var)));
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

    public static pga d(ws5 ws5Var, ws5 ws5Var2) {
        v2f.l(ws5Var, "set1");
        v2f.l(ws5Var2, "set2");
        return new pga(ws5Var, ws5Var2);
    }
}
