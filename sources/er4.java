// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class er4 {
    public static final er4 a = new er4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static cr4 a(nra nraVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(nraVar);
        if (obj != null) {
            return (cr4) obj;
        }
        cq4.f(nraVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(v03 v03Var) {
        dr4 dr4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (v03Var instanceof dr4) {
            dr4Var = (dr4) v03Var;
            int i2 = dr4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dr4Var.n = i2 - TLObject.FLAG_31;
                Object obj = dr4Var.f;
                i = dr4Var.n;
                v03 v03Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    wjf.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(kx6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = dr4Var.e;
                    linkedHashMap = dr4Var.d;
                    nra nraVar = dr4Var.c;
                    it = dr4Var.b;
                    LinkedHashMap linkedHashMap3 = dr4Var.a;
                    wjf.b(obj);
                    nraVar.getClass();
                    p23 p23Var = a(nraVar).b;
                    if (p23Var == null) {
                        linkedHashMap.put(key, p23Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        nraVar = (nra) entry.getKey();
                        wt2 wt2Var = new wt2((cr4) entry.getValue(), (byte) 1);
                        dr4Var.a = linkedHashMap;
                        dr4Var.b = it;
                        dr4Var.c = nraVar;
                        dr4Var.d = linkedHashMap;
                        dr4Var.e = key;
                        dr4Var.n = 1;
                        Object c = lge.c(o84.a, new xb3(wt2Var, v03Var2, b2), dr4Var);
                        r13 r13Var = r13.a;
                        if (c == r13Var) {
                            return r13Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        nraVar.getClass();
                        p23 p23Var2 = a(nraVar).b;
                        if (p23Var2 == null) {
                            cq4.f(nraVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        dr4Var = new dr4(this, v03Var);
        Object obj2 = dr4Var.f;
        i = dr4Var.n;
        v03 v03Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
