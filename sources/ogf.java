// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ogf {
    public static boolean a(lka lkaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof ftd) {
            collection = ((ftd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= lkaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= lkaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = lkaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
