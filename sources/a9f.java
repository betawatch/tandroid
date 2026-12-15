// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a9f {
    public static s8f a(Object obj, Object obj2) {
        s8f s8fVar = (s8f) obj;
        s8f s8fVar2 = (s8f) obj2;
        if (!s8fVar2.isEmpty()) {
            if (!s8fVar.a) {
                if (s8fVar.isEmpty()) {
                    s8fVar = new s8f();
                } else {
                    s8f s8fVar3 = new s8f(s8fVar);
                    s8fVar3.a = true;
                    s8fVar = s8fVar3;
                }
            }
            s8fVar.c();
            if (!s8fVar2.isEmpty()) {
                s8fVar.putAll(s8fVar2);
            }
        }
        return s8fVar;
    }

    public static void b(Object obj, Object obj2) {
        s8f s8fVar = (s8f) obj;
        if (obj2 != null) {
            pfc.e();
            return;
        }
        if (s8fVar.isEmpty()) {
            return;
        }
        Iterator it = s8fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
