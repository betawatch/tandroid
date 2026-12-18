// default package

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class kcf {
    public static boolean a(Iterable iterable, dz8 dz8Var) {
        Iterator it = iterable.iterator();
        nif.l(dz8Var, "predicate");
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (dz8Var.apply(it.next())) {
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
            return fr1.n(1, list);
        }
        wd5.o();
        return null;
    }

    public static void d(List list, dz8 dz8Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (dz8Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }
}
