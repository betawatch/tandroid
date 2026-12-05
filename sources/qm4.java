// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qm4 {
    public static final qm4 a = new qm4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static om4 a(cha chaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(chaVar);
        if (obj != null) {
            return (om4) obj;
        }
        ol4.g(chaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
        pm4 pm4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (wy2Var instanceof pm4) {
            pm4Var = (pm4) wy2Var;
            int i2 = pm4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pm4Var.n = i2 - TLObject.FLAG_31;
                Object obj = pm4Var.f;
                i = pm4Var.n;
                wy2 wy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    e6f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fp6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = pm4Var.e;
                    linkedHashMap = pm4Var.d;
                    cha chaVar = pm4Var.c;
                    it = pm4Var.b;
                    LinkedHashMap linkedHashMap3 = pm4Var.a;
                    e6f.b(obj);
                    chaVar.getClass();
                    q03 q03Var = a(chaVar).b;
                    if (q03Var == null) {
                        linkedHashMap.put(key, q03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        chaVar = (cha) entry.getKey();
                        xr2 xr2Var = new xr2((om4) entry.getValue(), (byte) 1);
                        pm4Var.a = linkedHashMap;
                        pm4Var.b = it;
                        pm4Var.c = chaVar;
                        pm4Var.d = linkedHashMap;
                        pm4Var.e = key;
                        pm4Var.n = 1;
                        Object c = z2e.c(y44.a, new v93(xr2Var, wy2Var2, b2), pm4Var);
                        sz2 sz2Var = sz2.a;
                        if (c == sz2Var) {
                            return sz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        chaVar.getClass();
                        q03 q03Var2 = a(chaVar).b;
                        if (q03Var2 == null) {
                            ol4.g(chaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        pm4Var = new pm4(this, wy2Var);
        Object obj2 = pm4Var.f;
        i = pm4Var.n;
        wy2 wy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
