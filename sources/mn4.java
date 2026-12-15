// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mn4 {
    public static final mn4 a = new mn4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static kn4 a(pja pjaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(pjaVar);
        if (obj != null) {
            return (kn4) obj;
        }
        lm4.h(pjaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
                    c9f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(or6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = ln4Var.e;
                    linkedHashMap = ln4Var.d;
                    pja pjaVar = ln4Var.c;
                    it = ln4Var.b;
                    LinkedHashMap linkedHashMap3 = ln4Var.a;
                    c9f.b(obj);
                    pjaVar.getClass();
                    k13 k13Var = a(pjaVar).b;
                    if (k13Var == null) {
                        linkedHashMap.put(key, k13Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        pjaVar = (pja) entry.getKey();
                        rs2 rs2Var = new rs2((kn4) entry.getValue(), (byte) 1);
                        ln4Var.a = linkedHashMap;
                        ln4Var.b = it;
                        ln4Var.c = pjaVar;
                        ln4Var.d = linkedHashMap;
                        ln4Var.e = key;
                        ln4Var.n = 1;
                        Object c = u5e.c(v54.a, new ra3(rs2Var, qz2Var2, b2), ln4Var);
                        m03 m03Var = m03.a;
                        if (c == m03Var) {
                            return m03Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        pjaVar.getClass();
                        k13 k13Var2 = a(pjaVar).b;
                        if (k13Var2 == null) {
                            lm4.h(pjaVar, " has not been registered.", "Subscriber ");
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
