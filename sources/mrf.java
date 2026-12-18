// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mrf {
    public static boolean a(lsa lsaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof p3e) {
            collection = ((p3e) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= lsaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= lsaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = lsaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
