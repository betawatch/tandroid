// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jjf {
    public static bjf a(Object obj, Object obj2) {
        bjf bjfVar = (bjf) obj;
        bjf bjfVar2 = (bjf) obj2;
        if (!bjfVar2.isEmpty()) {
            if (!bjfVar.a) {
                if (bjfVar.isEmpty()) {
                    bjfVar = new bjf();
                } else {
                    bjf bjfVar3 = new bjf(bjfVar);
                    bjfVar3.a = true;
                    bjfVar = bjfVar3;
                }
            }
            bjfVar.c();
            if (!bjfVar2.isEmpty()) {
                bjfVar.putAll(bjfVar2);
            }
        }
        return bjfVar;
    }

    public static void b(Object obj, Object obj2) {
        bjf bjfVar = (bjf) obj;
        if (obj2 != null) {
            nhc.g();
            return;
        }
        if (bjfVar.isEmpty()) {
            return;
        }
        Iterator it = bjfVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
