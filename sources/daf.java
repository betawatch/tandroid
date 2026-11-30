// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class daf {
    public static boolean a(yea yeaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof eod) {
            collection = ((eod) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= yeaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= yeaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = yeaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
