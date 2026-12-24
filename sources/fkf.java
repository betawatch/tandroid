// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class fkf {
    public static boolean a(lma lmaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof dyd) {
            collection = ((dyd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= lmaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= lmaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = lmaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
