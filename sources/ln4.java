// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ln4 {
    public static final ln4 a = new ln4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static jn4 a(oja ojaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ojaVar);
        if (obj != null) {
            return (jn4) obj;
        }
        km4.h(ojaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(qz2 qz2Var) {
        kn4 kn4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (qz2Var instanceof kn4) {
            kn4Var = (kn4) qz2Var;
            int i2 = kn4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kn4Var.n = i2 - TLObject.FLAG_31;
                Object obj = kn4Var.f;
                i = kn4Var.n;
                qz2 qz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    a9f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(nr6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = kn4Var.e;
                    linkedHashMap = kn4Var.d;
                    oja ojaVar = kn4Var.c;
                    it = kn4Var.b;
                    LinkedHashMap linkedHashMap3 = kn4Var.a;
                    a9f.b(obj);
                    ojaVar.getClass();
                    k13 k13Var = a(ojaVar).b;
                    if (k13Var == null) {
                        linkedHashMap.put(key, k13Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        ojaVar = (oja) entry.getKey();
                        rs2 rs2Var = new rs2((jn4) entry.getValue(), (byte) 1);
                        kn4Var.a = linkedHashMap;
                        kn4Var.b = it;
                        kn4Var.c = ojaVar;
                        kn4Var.d = linkedHashMap;
                        kn4Var.e = key;
                        kn4Var.n = 1;
                        Object c = s5e.c(u54.a, new ra3(rs2Var, qz2Var2, b2), kn4Var);
                        m03 m03Var = m03.a;
                        if (c == m03Var) {
                            return m03Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        ojaVar.getClass();
                        k13 k13Var2 = a(ojaVar).b;
                        if (k13Var2 == null) {
                            km4.h(ojaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        kn4Var = new kn4(this, qz2Var);
        Object obj2 = kn4Var.f;
        i = kn4Var.n;
        qz2 qz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
