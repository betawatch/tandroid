// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class in4 {
    public static final in4 a = new in4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static gn4 a(ola olaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(olaVar);
        if (obj != null) {
            return (gn4) obj;
        }
        nm4.g(olaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(nz2 nz2Var) {
        hn4 hn4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (nz2Var instanceof hn4) {
            hn4Var = (hn4) nz2Var;
            int i2 = hn4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hn4Var.n = i2 - TLObject.FLAG_31;
                Object obj = hn4Var.f;
                i = hn4Var.n;
                nz2 nz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    icf.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ss6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = hn4Var.e;
                    linkedHashMap = hn4Var.d;
                    ola olaVar = hn4Var.c;
                    it = hn4Var.b;
                    LinkedHashMap linkedHashMap3 = hn4Var.a;
                    icf.b(obj);
                    olaVar.getClass();
                    h13 h13Var = a(olaVar).b;
                    if (h13Var == null) {
                        linkedHashMap.put(key, h13Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        olaVar = (ola) entry.getKey();
                        ps2 ps2Var = new ps2((gn4) entry.getValue(), (byte) 1);
                        hn4Var.a = linkedHashMap;
                        hn4Var.b = it;
                        hn4Var.c = olaVar;
                        hn4Var.d = linkedHashMap;
                        hn4Var.e = key;
                        hn4Var.n = 1;
                        Object c = y8e.c(t54.a, new ma3(ps2Var, nz2Var2, b2), hn4Var);
                        j03 j03Var = j03.a;
                        if (c == j03Var) {
                            return j03Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        olaVar.getClass();
                        h13 h13Var2 = a(olaVar).b;
                        if (h13Var2 == null) {
                            nm4.g(olaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        hn4Var = new hn4(this, nz2Var);
        Object obj2 = hn4Var.f;
        i = hn4Var.n;
        nz2 nz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
