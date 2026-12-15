// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mn4 {
    public static final mn4 a = new mn4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static kn4 a(rja rjaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(rjaVar);
        if (obj != null) {
            return (kn4) obj;
        }
        lm4.h(rjaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
        ln4 ln4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (qz2Var instanceof ln4) {
            ln4Var = (ln4) qz2Var;
            int i2 = ln4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ln4Var.n = i2 - TLObject.FLAG_31;
                Object obj = ln4Var.f;
                i = ln4Var.n;
                qz2 qz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    e9f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(qr6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = ln4Var.e;
                    linkedHashMap = ln4Var.d;
                    rja rjaVar = ln4Var.c;
                    it = ln4Var.b;
                    LinkedHashMap linkedHashMap3 = ln4Var.a;
                    e9f.b(obj);
                    rjaVar.getClass();
                    k13 k13Var = a(rjaVar).b;
                    if (k13Var == null) {
                        linkedHashMap.put(key, k13Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        rjaVar = (rja) entry.getKey();
                        rs2 rs2Var = new rs2((kn4) entry.getValue(), (byte) 1);
                        ln4Var.a = linkedHashMap;
                        ln4Var.b = it;
                        ln4Var.c = rjaVar;
                        ln4Var.d = linkedHashMap;
                        ln4Var.e = key;
                        ln4Var.n = 1;
                        Object c = w5e.c(v54.a, new ra3(rs2Var, qz2Var2, b2), ln4Var);
                        m03 m03Var = m03.a;
                        if (c == m03Var) {
                            return m03Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        rjaVar.getClass();
                        k13 k13Var2 = a(rjaVar).b;
                        if (k13Var2 == null) {
                            lm4.h(rjaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        ln4Var = new ln4(this, qz2Var);
        Object obj2 = ln4Var.f;
        i = ln4Var.n;
        qz2 qz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
