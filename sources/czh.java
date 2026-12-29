// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class czh {
    public static uyh a(Object obj, Object obj2) {
        uyh uyhVar = (uyh) obj;
        uyh uyhVar2 = (uyh) obj2;
        if (!uyhVar2.isEmpty()) {
            if (!uyhVar.a) {
                if (uyhVar.isEmpty()) {
                    uyhVar = new uyh();
                } else {
                    uyh uyhVar3 = new uyh(uyhVar);
                    uyhVar3.a = true;
                    uyhVar = uyhVar3;
                }
            }
            uyhVar.c();
            if (!uyhVar2.isEmpty()) {
                uyhVar.putAll(uyhVar2);
            }
        }
        return uyhVar;
    }

    public static void b(Object obj, Object obj2) {
        uyh uyhVar = (uyh) obj;
        if (obj2 != null) {
            cze.e();
            return;
        }
        if (uyhVar.isEmpty()) {
            return;
        }
        Iterator it = uyhVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
