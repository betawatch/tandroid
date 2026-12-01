// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class r3f {
    public static j3f a(Object obj, Object obj2) {
        j3f j3fVar = (j3f) obj;
        j3f j3fVar2 = (j3f) obj2;
        if (!j3fVar2.isEmpty()) {
            if (!j3fVar.a) {
                if (j3fVar.isEmpty()) {
                    j3fVar = new j3f();
                } else {
                    j3f j3fVar3 = new j3f(j3fVar);
                    j3fVar3.a = true;
                    j3fVar = j3fVar3;
                }
            }
            j3fVar.c();
            if (!j3fVar2.isEmpty()) {
                j3fVar.putAll(j3fVar2);
            }
        }
        return j3fVar;
    }

    public static void b(Object obj, Object obj2) {
        j3f j3fVar = (j3f) obj;
        if (obj2 != null) {
            kic.d();
            return;
        }
        if (j3fVar.isEmpty()) {
            return;
        }
        Iterator it = j3fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
