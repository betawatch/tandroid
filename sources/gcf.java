// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class gcf {
    public static boolean a(sga sgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof iqd) {
            collection = ((iqd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= sgaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= sgaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = sgaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
