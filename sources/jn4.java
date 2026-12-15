// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jn4 {
    public static final jn4 a = new jn4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static hn4 a(lja ljaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ljaVar);
        if (obj != null) {
            return (hn4) obj;
        }
        im4.h(ljaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
        in4 in4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (qz2Var instanceof in4) {
            in4Var = (in4) qz2Var;
            int i2 = in4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                in4Var.n = i2 - TLObject.FLAG_31;
                Object obj = in4Var.f;
                i = in4Var.n;
                qz2 qz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    q8f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(lr6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = in4Var.e;
                    linkedHashMap = in4Var.d;
                    lja ljaVar = in4Var.c;
                    it = in4Var.b;
                    LinkedHashMap linkedHashMap3 = in4Var.a;
                    q8f.b(obj);
                    ljaVar.getClass();
                    k13 k13Var = a(ljaVar).b;
                    if (k13Var == null) {
                        linkedHashMap.put(key, k13Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        ljaVar = (lja) entry.getKey();
                        rs2 rs2Var = new rs2((hn4) entry.getValue(), (byte) 1);
                        in4Var.a = linkedHashMap;
                        in4Var.b = it;
                        in4Var.c = ljaVar;
                        in4Var.d = linkedHashMap;
                        in4Var.e = key;
                        in4Var.n = 1;
                        Object c = i5e.c(s54.a, new ra3(rs2Var, qz2Var2, b2), in4Var);
                        m03 m03Var = m03.a;
                        if (c == m03Var) {
                            return m03Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        ljaVar.getClass();
                        k13 k13Var2 = a(ljaVar).b;
                        if (k13Var2 == null) {
                            im4.h(ljaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        in4Var = new in4(this, qz2Var);
        Object obj2 = in4Var.f;
        i = in4Var.n;
        qz2 qz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
