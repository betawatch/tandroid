// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c5h {
    public static u4h a(Object obj, Object obj2) {
        u4h u4hVar = (u4h) obj;
        u4h u4hVar2 = (u4h) obj2;
        if (!u4hVar2.isEmpty()) {
            if (!u4hVar.a) {
                if (u4hVar.isEmpty()) {
                    u4hVar = new u4h();
                } else {
                    u4h u4hVar3 = new u4h(u4hVar);
                    u4hVar3.a = true;
                    u4hVar = u4hVar3;
                }
            }
            u4hVar.c();
            if (!u4hVar2.isEmpty()) {
                u4hVar.putAll(u4hVar2);
            }
        }
        return u4hVar;
    }

    public static void b(Object obj, Object obj2) {
        u4h u4hVar = (u4h) obj;
        if (obj2 != null) {
            zwd.f();
            return;
        }
        if (u4hVar.isEmpty()) {
            return;
        }
        Iterator it = u4hVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
