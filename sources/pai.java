// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pai {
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

    public static haa b(Set set, xl8 xl8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof haa)) {
                return new iaa(set2, xl8Var);
            }
            haa haaVar = (haa) set2;
            xl8 xl8Var2 = haaVar.b;
            xl8Var2.getClass();
            return new iaa((SortedSet) haaVar.a, new yl8(Arrays.asList(xl8Var2, xl8Var)));
        }
        if (!(set instanceof haa)) {
            set.getClass();
            return new haa(set, xl8Var);
        }
        haa haaVar2 = (haa) set;
        xl8 xl8Var3 = haaVar2.b;
        xl8Var3.getClass();
        return new haa(haaVar2.a, new yl8(Arrays.asList(xl8Var3, xl8Var)));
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

    public static gaa d(jq5 jq5Var, jq5 jq5Var2) {
        d7i.l(jq5Var, "set1");
        d7i.l(jq5Var2, "set2");
        return new gaa(jq5Var, jq5Var2, (byte) 0);
    }
}
