// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lcf {
    public static dcf a(Object obj, Object obj2) {
        dcf dcfVar = (dcf) obj;
        dcf dcfVar2 = (dcf) obj2;
        if (!dcfVar2.isEmpty()) {
            if (!dcfVar.a) {
                if (dcfVar.isEmpty()) {
                    dcfVar = new dcf();
                } else {
                    dcf dcfVar3 = new dcf(dcfVar);
                    dcfVar3.a = true;
                    dcfVar = dcfVar3;
                }
            }
            dcfVar.c();
            if (!dcfVar2.isEmpty()) {
                dcfVar.putAll(dcfVar2);
            }
        }
        return dcfVar;
    }

    public static void b(Object obj, Object obj2) {
        dcf dcfVar = (dcf) obj;
        if (obj2 != null) {
            xhc.e();
            return;
        }
        if (dcfVar.isEmpty()) {
            return;
        }
        Iterator it = dcfVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
