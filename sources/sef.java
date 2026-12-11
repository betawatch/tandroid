// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class sef {
    public static boolean a(yia yiaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof psd) {
            collection = ((psd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= yiaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= yiaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = yiaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
