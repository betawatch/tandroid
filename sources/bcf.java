// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class bcf {
    public static boolean a(sga sgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof xod) {
            collection = ((xod) collection).zza();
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
