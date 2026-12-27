// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n3h {
    public static f3h a(Object obj, Object obj2) {
        f3h f3hVar = (f3h) obj;
        f3h f3hVar2 = (f3h) obj2;
        if (!f3hVar2.isEmpty()) {
            if (!f3hVar.a) {
                if (f3hVar.isEmpty()) {
                    f3hVar = new f3h();
                } else {
                    f3h f3hVar3 = new f3h(f3hVar);
                    f3hVar3.a = true;
                    f3hVar = f3hVar3;
                }
            }
            f3hVar.c();
            if (!f3hVar2.isEmpty()) {
                f3hVar.putAll(f3hVar2);
            }
        }
        return f3hVar;
    }

    public static void b(Object obj, Object obj2) {
        f3h f3hVar = (f3h) obj;
        if (obj2 != null) {
            mvd.f();
            return;
        }
        if (f3hVar.isEmpty()) {
            return;
        }
        Iterator it = f3hVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
