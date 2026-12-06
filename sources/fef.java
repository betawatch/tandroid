// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class fef {
    public static boolean a(kia kiaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof dsd) {
            collection = ((dsd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= kiaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= kiaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = kiaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
