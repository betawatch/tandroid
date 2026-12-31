// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ul4 {
    public static final ul4 a = new ul4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static sl4 a(aea aeaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(aeaVar);
        if (obj != null) {
            return (sl4) obj;
        }
        tk4.f(aeaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(hx2 hx2Var) {
        tl4 tl4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (hx2Var instanceof tl4) {
            tl4Var = (tl4) hx2Var;
            int i2 = tl4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tl4Var.n = i2 - TLObject.FLAG_31;
                Object obj = tl4Var.f;
                i = tl4Var.n;
                hx2 hx2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    x7i.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(bp6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = tl4Var.e;
                    linkedHashMap = tl4Var.d;
                    aea aeaVar = tl4Var.c;
                    it = tl4Var.b;
                    LinkedHashMap linkedHashMap3 = tl4Var.a;
                    x7i.b(obj);
                    aeaVar.getClass();
                    bz2 bz2Var = a(aeaVar).b;
                    if (bz2Var == null) {
                        linkedHashMap.put(key, bz2Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        aeaVar = (aea) entry.getKey();
                        nq2 nq2Var = new nq2((sl4) entry.getValue(), (byte) 1);
                        tl4Var.a = linkedHashMap;
                        tl4Var.b = it;
                        tl4Var.c = aeaVar;
                        tl4Var.d = linkedHashMap;
                        tl4Var.e = key;
                        tl4Var.n = 1;
                        Object c = w4h.c(c44.a, new i83(nq2Var, hx2Var2, b2), tl4Var);
                        dy2 dy2Var = dy2.a;
                        if (c == dy2Var) {
                            return dy2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        aeaVar.getClass();
                        bz2 bz2Var2 = a(aeaVar).b;
                        if (bz2Var2 == null) {
                            tk4.f(aeaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        tl4Var = new tl4(this, hx2Var);
        Object obj2 = tl4Var.f;
        i = tl4Var.n;
        hx2 hx2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
