// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class sgf {
    public static boolean a(oka okaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof jtd) {
            collection = ((jtd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= okaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= okaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = okaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
