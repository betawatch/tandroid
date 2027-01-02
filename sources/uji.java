// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class uji {
    public static boolean a(jaa jaaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof gsg) {
            collection = ((gsg) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= jaaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= jaaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = jaaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
