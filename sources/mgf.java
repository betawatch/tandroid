// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class mgf {
    public static boolean a(ika ikaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof gud) {
            collection = ((gud) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= ikaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= ikaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = ikaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
