// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q6i {
    public static i6i a(Object obj, Object obj2) {
        i6i i6iVar = (i6i) obj;
        i6i i6iVar2 = (i6i) obj2;
        if (!i6iVar2.isEmpty()) {
            if (!i6iVar.a) {
                if (i6iVar.isEmpty()) {
                    i6iVar = new i6i();
                } else {
                    i6i i6iVar3 = new i6i(i6iVar);
                    i6iVar3.a = true;
                    i6iVar = i6iVar3;
                }
            }
            i6iVar.c();
            if (!i6iVar2.isEmpty()) {
                i6iVar.putAll(i6iVar2);
            }
        }
        return i6iVar;
    }

    public static void b(Object obj, Object obj2) {
        i6i i6iVar = (i6i) obj;
        if (obj2 != null) {
            v8f.e();
            return;
        }
        if (i6iVar.isEmpty()) {
            return;
        }
        Iterator it = i6iVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
