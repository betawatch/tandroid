// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class f8f {
    public static boolean a(sda sdaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof bld) {
            collection = ((bld) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= sdaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= sdaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = sdaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
