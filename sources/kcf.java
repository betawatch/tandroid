// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kcf {
    public static ccf a(Object obj, Object obj2) {
        ccf ccfVar = (ccf) obj;
        ccf ccfVar2 = (ccf) obj2;
        if (!ccfVar2.isEmpty()) {
            if (!ccfVar.a) {
                if (ccfVar.isEmpty()) {
                    ccfVar = new ccf();
                } else {
                    ccf ccfVar3 = new ccf(ccfVar);
                    ccfVar3.a = true;
                    ccfVar = ccfVar3;
                }
            }
            ccfVar.c();
            if (!ccfVar2.isEmpty()) {
                ccfVar.putAll(ccfVar2);
            }
        }
        return ccfVar;
    }

    public static void b(Object obj, Object obj2) {
        ccf ccfVar = (ccf) obj;
        if (obj2 != null) {
            gic.e();
            return;
        }
        if (ccfVar.isEmpty()) {
            return;
        }
        Iterator it = ccfVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
