// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class hcf {
    public static boolean a(sga sgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof jqd) {
            collection = ((jqd) collection).zza();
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
