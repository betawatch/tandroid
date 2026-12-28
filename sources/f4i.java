// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class f4i {
    public static boolean a(lja ljaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof dhg) {
            collection = ((dhg) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= ljaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= ljaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = ljaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
