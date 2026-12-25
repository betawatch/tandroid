// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class amf {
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

    public static ata b(Set set, rz8 rz8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof ata)) {
                return new bta(set2, rz8Var);
            }
            ata ataVar = (ata) set2;
            rz8 rz8Var2 = ataVar.b;
            rz8Var2.getClass();
            return new bta((SortedSet) ataVar.a, new sz8(Arrays.asList(rz8Var2, rz8Var)));
        }
        if (!(set instanceof ata)) {
            set.getClass();
            return new ata(set, rz8Var);
        }
        ata ataVar2 = (ata) set;
        rz8 rz8Var3 = ataVar2.b;
        rz8Var3.getClass();
        return new ata(ataVar2.a, new sz8(Arrays.asList(rz8Var3, rz8Var)));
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

    public static zsa d(j16 j16Var, j16 j16Var2) {
        tjf.l(j16Var, "set1");
        tjf.l(j16Var2, "set2");
        return new zsa(j16Var, j16Var2, (byte) 0);
    }
}
