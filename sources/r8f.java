// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class r8f {
    public static boolean a(yda ydaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof nld) {
            collection = ((nld) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= ydaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= ydaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = ydaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
