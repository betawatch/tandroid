// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class gcf {
    public static boolean a(rga rgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof iqd) {
            collection = ((iqd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= rgaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= rgaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = rgaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
