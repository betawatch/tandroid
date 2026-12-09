// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class tef {
    public static boolean a(fja fjaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof krd) {
            collection = ((krd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= fjaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= fjaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = fjaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
