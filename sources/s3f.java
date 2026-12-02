// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class s3f {
    public static k3f a(Object obj, Object obj2) {
        k3f k3fVar = (k3f) obj;
        k3f k3fVar2 = (k3f) obj2;
        if (!k3fVar2.isEmpty()) {
            if (!k3fVar.a) {
                if (k3fVar.isEmpty()) {
                    k3fVar = new k3f();
                } else {
                    k3f k3fVar3 = new k3f(k3fVar);
                    k3fVar3.a = true;
                    k3fVar = k3fVar3;
                }
            }
            k3fVar.c();
            if (!k3fVar2.isEmpty()) {
                k3fVar.putAll(k3fVar2);
            }
        }
        return k3fVar;
    }

    public static void b(Object obj, Object obj2) {
        k3f k3fVar = (k3f) obj;
        if (obj2 != null) {
            nic.d();
            return;
        }
        if (k3fVar.isEmpty()) {
            return;
        }
        Iterator it = k3fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
