// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nkf {
    public static fkf a(Object obj, Object obj2) {
        fkf fkfVar = (fkf) obj;
        fkf fkfVar2 = (fkf) obj2;
        if (!fkfVar2.isEmpty()) {
            if (!fkfVar.a) {
                if (fkfVar.isEmpty()) {
                    fkfVar = new fkf();
                } else {
                    fkf fkfVar3 = new fkf(fkfVar);
                    fkfVar3.a = true;
                    fkfVar = fkfVar3;
                }
            }
            fkfVar.c();
            if (!fkfVar2.isEmpty()) {
                fkfVar.putAll(fkfVar2);
            }
        }
        return fkfVar;
    }

    public static void b(Object obj, Object obj2) {
        fkf fkfVar = (fkf) obj;
        if (obj2 != null) {
            qac.n();
            return;
        }
        if (fkfVar.isEmpty()) {
            return;
        }
        Iterator it = fkfVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
