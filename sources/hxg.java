// default package

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class hxg {
    public static boolean a(Iterable iterable, nz8 nz8Var) {
        Iterator it = iterable.iterator();
        v2h.l(nz8Var, "predicate");
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (nz8Var.apply(it.next())) {
                break;
            }
            i++;
        }
        return i != -1;
    }

    public static Object b(AbstractCollection abstractCollection, Object obj) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : obj;
    }

    public static Object c(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return wr1.n(1, list);
        }
        we5.n();
        return null;
    }

    public static void d(List list, nz8 nz8Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (nz8Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }
}
