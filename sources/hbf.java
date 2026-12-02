// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class hbf {
    public static boolean a(dga dgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof jpd) {
            collection = ((jpd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= dgaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= dgaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = dgaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
