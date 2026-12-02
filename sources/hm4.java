// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hm4 {
    public static final hm4 a = new hm4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static fm4 a(vfa vfaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(vfaVar);
        if (obj != null) {
            return (fm4) obj;
        }
        el4.g(vfaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(wy2 wy2Var) {
        gm4 gm4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (wy2Var instanceof gm4) {
            gm4Var = (gm4) wy2Var;
            int i2 = gm4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gm4Var.n = i2 - TLObject.FLAG_31;
                Object obj = gm4Var.f;
                i = gm4Var.n;
                wy2 wy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    k4f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(uo6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = gm4Var.e;
                    linkedHashMap = gm4Var.d;
                    vfa vfaVar = gm4Var.c;
                    it = gm4Var.b;
                    LinkedHashMap linkedHashMap3 = gm4Var.a;
                    k4f.b(obj);
                    vfaVar.getClass();
                    q03 q03Var = a(vfaVar).b;
                    if (q03Var == null) {
                        linkedHashMap.put(key, q03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        vfaVar = (vfa) entry.getKey();
                        wr2 wr2Var = new wr2((fm4) entry.getValue(), (byte) 1);
                        gm4Var.a = linkedHashMap;
                        gm4Var.b = it;
                        gm4Var.c = vfaVar;
                        gm4Var.d = linkedHashMap;
                        gm4Var.e = key;
                        gm4Var.n = 1;
                        Object c = k1e.c(x44.a, new v93(wr2Var, wy2Var2, b2), gm4Var);
                        sz2 sz2Var = sz2.a;
                        if (c == sz2Var) {
                            return sz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        vfaVar.getClass();
                        q03 q03Var2 = a(vfaVar).b;
                        if (q03Var2 == null) {
                            el4.g(vfaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        gm4Var = new gm4(this, wy2Var);
        Object obj2 = gm4Var.f;
        i = gm4Var.n;
        wy2 wy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
