// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j6i {
    public static b6i a(Object obj, Object obj2) {
        b6i b6iVar = (b6i) obj;
        b6i b6iVar2 = (b6i) obj2;
        if (!b6iVar2.isEmpty()) {
            if (!b6iVar.a) {
                if (b6iVar.isEmpty()) {
                    b6iVar = new b6i();
                } else {
                    b6i b6iVar3 = new b6i(b6iVar);
                    b6iVar3.a = true;
                    b6iVar = b6iVar3;
                }
            }
            b6iVar.c();
            if (!b6iVar2.isEmpty()) {
                b6iVar.putAll(b6iVar2);
            }
        }
        return b6iVar;
    }

    public static void b(Object obj, Object obj2) {
        b6i b6iVar = (b6i) obj;
        if (obj2 != null) {
            o7f.e();
            return;
        }
        if (b6iVar.isEmpty()) {
            return;
        }
        Iterator it = b6iVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
