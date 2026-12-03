// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gm4 {
    public static final gm4 a = new gm4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static em4 a(ufa ufaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ufaVar);
        if (obj != null) {
            return (em4) obj;
        }
        dl4.g(ufaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
        fm4 fm4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (wy2Var instanceof fm4) {
            fm4Var = (fm4) wy2Var;
            int i2 = fm4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fm4Var.n = i2 - TLObject.FLAG_31;
                Object obj = fm4Var.f;
                i = fm4Var.n;
                wy2 wy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    j4f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(to6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = fm4Var.e;
                    linkedHashMap = fm4Var.d;
                    ufa ufaVar = fm4Var.c;
                    it = fm4Var.b;
                    LinkedHashMap linkedHashMap3 = fm4Var.a;
                    j4f.b(obj);
                    ufaVar.getClass();
                    q03 q03Var = a(ufaVar).b;
                    if (q03Var == null) {
                        linkedHashMap.put(key, q03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        ufaVar = (ufa) entry.getKey();
                        wr2 wr2Var = new wr2((em4) entry.getValue(), (byte) 1);
                        fm4Var.a = linkedHashMap;
                        fm4Var.b = it;
                        fm4Var.c = ufaVar;
                        fm4Var.d = linkedHashMap;
                        fm4Var.e = key;
                        fm4Var.n = 1;
                        Object c = j1e.c(x44.a, new v93(wr2Var, wy2Var2, b2), fm4Var);
                        sz2 sz2Var = sz2.a;
                        if (c == sz2Var) {
                            return sz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        ufaVar.getClass();
                        q03 q03Var2 = a(ufaVar).b;
                        if (q03Var2 == null) {
                            dl4.g(ufaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        fm4Var = new fm4(this, wy2Var);
        Object obj2 = fm4Var.f;
        i = fm4Var.n;
        wy2 wy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
