// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rsf {
    public static boolean a(cta ctaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof v4e) {
            collection = ((v4e) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= ctaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= ctaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = ctaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
