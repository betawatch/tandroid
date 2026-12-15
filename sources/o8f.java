// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o8f {
    public static g8f a(Object obj, Object obj2) {
        g8f g8fVar = (g8f) obj;
        g8f g8fVar2 = (g8f) obj2;
        if (!g8fVar2.isEmpty()) {
            if (!g8fVar.a) {
                if (g8fVar.isEmpty()) {
                    g8fVar = new g8f();
                } else {
                    g8f g8fVar3 = new g8f(g8fVar);
                    g8fVar3.a = true;
                    g8fVar = g8fVar3;
                }
            }
            g8fVar.c();
            if (!g8fVar2.isEmpty()) {
                g8fVar.putAll(g8fVar2);
            }
        }
        return g8fVar;
    }

    public static void b(Object obj, Object obj2) {
        g8f g8fVar = (g8f) obj;
        if (obj2 != null) {
            gfc.e();
            return;
        }
        if (g8fVar.isEmpty()) {
            return;
        }
        Iterator it = g8fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
