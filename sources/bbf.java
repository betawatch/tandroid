// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class bbf {
    public static boolean a(cga cgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof xnd) {
            collection = ((xnd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= cgaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= cgaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = cgaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
