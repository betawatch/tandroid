// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k6f {
    public static c6f a(Object obj, Object obj2) {
        c6f c6fVar = (c6f) obj;
        c6f c6fVar2 = (c6f) obj2;
        if (!c6fVar2.isEmpty()) {
            if (!c6fVar.a) {
                if (c6fVar.isEmpty()) {
                    c6fVar = new c6f();
                } else {
                    c6f c6fVar3 = new c6f(c6fVar);
                    c6fVar3.a = true;
                    c6fVar = c6fVar3;
                }
            }
            c6fVar.c();
            if (!c6fVar2.isEmpty()) {
                c6fVar.putAll(c6fVar2);
            }
        }
        return c6fVar;
    }

    public static void b(Object obj, Object obj2) {
        c6f c6fVar = (c6f) obj;
        if (obj2 != null) {
            lec.d();
            return;
        }
        if (c6fVar.isEmpty()) {
            return;
        }
        Iterator it = c6fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
