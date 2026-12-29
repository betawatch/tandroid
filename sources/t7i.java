// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class t7i {
    public static boolean a(gla glaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof ljg) {
            collection = ((ljg) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= glaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= glaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = glaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
