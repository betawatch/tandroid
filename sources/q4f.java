// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class q4f {
    public static i4f a(Object obj, Object obj2) {
        i4f i4fVar = (i4f) obj;
        i4f i4fVar2 = (i4f) obj2;
        if (!i4fVar2.isEmpty()) {
            if (!i4fVar.a) {
                if (i4fVar.isEmpty()) {
                    i4fVar = new i4f();
                } else {
                    i4f i4fVar3 = new i4f(i4fVar);
                    i4fVar3.a = true;
                    i4fVar = i4fVar3;
                }
            }
            i4fVar.c();
            if (!i4fVar2.isEmpty()) {
                i4fVar.putAll(i4fVar2);
            }
        }
        return i4fVar;
    }

    public static void b(Object obj, Object obj2) {
        i4f i4fVar = (i4f) obj;
        if (obj2 != null) {
            rkc.c();
            return;
        }
        if (i4fVar.isEmpty()) {
            return;
        }
        Iterator it = i4fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
