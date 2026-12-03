// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
    public final Object b(xy2 xy2Var) {
        gm4 gm4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (xy2Var instanceof gm4) {
            gm4Var = (gm4) xy2Var;
            int i2 = gm4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gm4Var.n = i2 - TLObject.FLAG_31;
                Object obj = gm4Var.f;
                i = gm4Var.n;
                xy2 xy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    j4f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(vo6.b(map.size()));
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
                    j4f.b(obj);
                    vfaVar.getClass();
                    r03 r03Var = a(vfaVar).b;
                    if (r03Var == null) {
                        linkedHashMap.put(key, r03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        vfaVar = (vfa) entry.getKey();
                        xr2 xr2Var = new xr2((fm4) entry.getValue(), (byte) 1);
                        gm4Var.a = linkedHashMap;
                        gm4Var.b = it;
                        gm4Var.c = vfaVar;
                        gm4Var.d = linkedHashMap;
                        gm4Var.e = key;
                        gm4Var.n = 1;
                        Object c = j1e.c(y44.a, new w93(xr2Var, xy2Var2, b2), gm4Var);
                        tz2 tz2Var = tz2.a;
                        if (c == tz2Var) {
                            return tz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        vfaVar.getClass();
                        r03 r03Var2 = a(vfaVar).b;
                        if (r03Var2 == null) {
                            el4.g(vfaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        gm4Var = new gm4(this, xy2Var);
        Object obj2 = gm4Var.f;
        i = gm4Var.n;
        xy2 xy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
