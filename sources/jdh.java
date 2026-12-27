// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class jdh {
    public static boolean a(vta vtaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof lpf) {
            collection = ((lpf) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= vtaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= vtaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = vtaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
