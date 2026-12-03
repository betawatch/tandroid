// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class p4f {
    public static h4f a(Object obj, Object obj2) {
        h4f h4fVar = (h4f) obj;
        h4f h4fVar2 = (h4f) obj2;
        if (!h4fVar2.isEmpty()) {
            if (!h4fVar.a) {
                if (h4fVar.isEmpty()) {
                    h4fVar = new h4f();
                } else {
                    h4f h4fVar3 = new h4f(h4fVar);
                    h4fVar3.a = true;
                    h4fVar = h4fVar3;
                }
            }
            h4fVar.c();
            if (!h4fVar2.isEmpty()) {
                h4fVar.putAll(h4fVar2);
            }
        }
        return h4fVar;
    }

    public static void b(Object obj, Object obj2) {
        h4f h4fVar = (h4f) obj;
        if (obj2 != null) {
            rkc.c();
            return;
        }
        if (h4fVar.isEmpty()) {
            return;
        }
        Iterator it = h4fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
