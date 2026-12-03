// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
