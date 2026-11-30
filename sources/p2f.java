// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p2f {
    public static h2f a(Object obj, Object obj2) {
        h2f h2fVar = (h2f) obj;
        h2f h2fVar2 = (h2f) obj2;
        if (!h2fVar2.isEmpty()) {
            if (!h2fVar.a) {
                if (h2fVar.isEmpty()) {
                    h2fVar = new h2f();
                } else {
                    h2f h2fVar3 = new h2f(h2fVar);
                    h2fVar3.a = true;
                    h2fVar = h2fVar3;
                }
            }
            h2fVar.c();
            if (!h2fVar2.isEmpty()) {
                h2fVar.putAll(h2fVar2);
            }
        }
        return h2fVar;
    }

    public static void b(Object obj, Object obj2) {
        h2f h2fVar = (h2f) obj;
        if (obj2 != null) {
            fhc.d();
            return;
        }
        if (h2fVar.isEmpty()) {
            return;
        }
        Iterator it = h2fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
