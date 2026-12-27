// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cs4 {
    public static final cs4 a = new cs4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static as4 a(wsa wsaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(wsaVar);
        if (obj != null) {
            return (as4) obj;
        }
        ar4.f(wsaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0092 -> B:10:0x0093). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(p13 p13Var) {
        bs4 bs4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (p13Var instanceof bs4) {
            bs4Var = (bs4) p13Var;
            int i2 = bs4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bs4Var.n = i2 - TLObject.FLAG_31;
                Object obj = bs4Var.f;
                i = bs4Var.n;
                p13 p13Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    q5h.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ny6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = bs4Var.e;
                    linkedHashMap = bs4Var.d;
                    wsa wsaVar = bs4Var.c;
                    it = bs4Var.b;
                    LinkedHashMap linkedHashMap3 = bs4Var.a;
                    q5h.b(obj);
                    wsaVar.getClass();
                    j33 j33Var = a(wsaVar).b;
                    if (j33Var == null) {
                        linkedHashMap.put(key, j33Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        wsaVar = (wsa) entry.getKey();
                        ru2 ru2Var = new ru2((as4) entry.getValue(), (byte) 1);
                        bs4Var.a = linkedHashMap;
                        bs4Var.b = it;
                        bs4Var.c = wsaVar;
                        bs4Var.d = linkedHashMap;
                        bs4Var.e = key;
                        bs4Var.n = 1;
                        Object c = i2g.c(p94.a, new tc3(ru2Var, p13Var2, b2), bs4Var);
                        l23 l23Var = l23.a;
                        if (c == l23Var) {
                            return l23Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        wsaVar.getClass();
                        j33 j33Var2 = a(wsaVar).b;
                        if (j33Var2 == null) {
                            ar4.f(wsaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        bs4Var = new bs4(this, p13Var);
        Object obj2 = bs4Var.f;
        i = bs4Var.n;
        p13 p13Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
