// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e7f {
    public static w6f a(Object obj, Object obj2) {
        w6f w6fVar = (w6f) obj;
        w6f w6fVar2 = (w6f) obj2;
        if (!w6fVar2.isEmpty()) {
            if (!w6fVar.a) {
                if (w6fVar.isEmpty()) {
                    w6fVar = new w6f();
                } else {
                    w6f w6fVar3 = new w6f(w6fVar);
                    w6fVar3.a = true;
                    w6fVar = w6fVar3;
                }
            }
            w6fVar.c();
            if (!w6fVar2.isEmpty()) {
                w6fVar.putAll(w6fVar2);
            }
        }
        return w6fVar;
    }

    public static void b(Object obj, Object obj2) {
        w6f w6fVar = (w6f) obj;
        if (obj2 != null) {
            ffc.d();
            return;
        }
        if (w6fVar.isEmpty()) {
            return;
        }
        Iterator it = w6fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
