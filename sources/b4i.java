// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class b4i {
    public static z0i a;

    public static synchronized h3i a(l2i l2iVar) {
        h3i h3iVar;
        synchronized (b4i.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 1);
                a = z0iVar;
            }
            h3iVar = (h3i) z0iVar.c(l2iVar);
        }
        return h3iVar;
    }

    public static boolean b(lja ljaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof rfg) {
            collection = ((rfg) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= ljaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= ljaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = ljaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
