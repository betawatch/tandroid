// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
