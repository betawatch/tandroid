// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g6f {
    public static y5f a(Object obj, Object obj2) {
        y5f y5fVar = (y5f) obj;
        y5f y5fVar2 = (y5f) obj2;
        if (!y5fVar2.isEmpty()) {
            if (!y5fVar.a) {
                if (y5fVar.isEmpty()) {
                    y5fVar = new y5f();
                } else {
                    y5f y5fVar3 = new y5f(y5fVar);
                    y5fVar3.a = true;
                    y5fVar = y5fVar3;
                }
            }
            y5fVar.c();
            if (!y5fVar2.isEmpty()) {
                y5fVar.putAll(y5fVar2);
            }
        }
        return y5fVar;
    }

    public static void b(Object obj, Object obj2) {
        y5f y5fVar = (y5f) obj;
        if (obj2 != null) {
            ucc.d();
            return;
        }
        if (y5fVar.isEmpty()) {
            return;
        }
        Iterator it = y5fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
