// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class chi {
    public static boolean a(vea veaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof crg) {
            collection = ((crg) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= veaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= veaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = veaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
