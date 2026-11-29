// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i1f {
    public static a1f a(Object obj, Object obj2) {
        a1f a1fVar = (a1f) obj;
        a1f a1fVar2 = (a1f) obj2;
        if (!a1fVar2.isEmpty()) {
            if (!a1fVar.a) {
                if (a1fVar.isEmpty()) {
                    a1fVar = new a1f();
                } else {
                    a1f a1fVar3 = new a1f(a1fVar);
                    a1fVar3.a = true;
                    a1fVar = a1fVar3;
                }
            }
            a1fVar.c();
            if (!a1fVar2.isEmpty()) {
                a1fVar.putAll(a1fVar2);
            }
        }
        return a1fVar;
    }

    public static void b(Object obj, Object obj2) {
        a1f a1fVar = (a1f) obj;
        if (obj2 != null) {
            xjc.d();
            return;
        }
        if (a1fVar.isEmpty()) {
            return;
        }
        Iterator it = a1fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
