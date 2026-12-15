// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c9f {
    public static u8f a(Object obj, Object obj2) {
        u8f u8fVar = (u8f) obj;
        u8f u8fVar2 = (u8f) obj2;
        if (!u8fVar2.isEmpty()) {
            if (!u8fVar.a) {
                if (u8fVar.isEmpty()) {
                    u8fVar = new u8f();
                } else {
                    u8f u8fVar3 = new u8f(u8fVar);
                    u8fVar3.a = true;
                    u8fVar = u8fVar3;
                }
            }
            u8fVar.c();
            if (!u8fVar2.isEmpty()) {
                u8fVar.putAll(u8fVar2);
            }
        }
        return u8fVar;
    }

    public static void b(Object obj, Object obj2) {
        u8f u8fVar = (u8f) obj;
        if (obj2 != null) {
            rfc.e();
            return;
        }
        if (u8fVar.isEmpty()) {
            return;
        }
        Iterator it = u8fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
