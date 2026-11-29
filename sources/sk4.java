// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sk4 {
    public static final sk4 a = new sk4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static qk4 a(bda bdaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(bdaVar);
        if (obj != null) {
            return (qk4) obj;
        }
        qj4.h(bdaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(fy2 fy2Var) {
        rk4 rk4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (fy2Var instanceof rk4) {
            rk4Var = (rk4) fy2Var;
            int i2 = rk4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rk4Var.n = i2 - TLObject.FLAG_31;
                Object obj = rk4Var.f;
                i = rk4Var.n;
                fy2 fy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    w0f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(um6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = rk4Var.e;
                    linkedHashMap = rk4Var.d;
                    bda bdaVar = rk4Var.c;
                    it = rk4Var.b;
                    LinkedHashMap linkedHashMap3 = rk4Var.a;
                    w0f.b(obj);
                    bdaVar.getClass();
                    zz2 zz2Var = a(bdaVar).b;
                    if (zz2Var == null) {
                        linkedHashMap.put(key, zz2Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        bdaVar = (bda) entry.getKey();
                        mr2 mr2Var = new mr2((qk4) entry.getValue(), (byte) 1);
                        rk4Var.a = linkedHashMap;
                        rk4Var.b = it;
                        rk4Var.c = bdaVar;
                        rk4Var.d = linkedHashMap;
                        rk4Var.e = key;
                        rk4Var.n = 1;
                        Object c = vxd.c(z34.a, new e93(mr2Var, fy2Var2, b2), rk4Var);
                        bz2 bz2Var = bz2.a;
                        if (c == bz2Var) {
                            return bz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        bdaVar.getClass();
                        zz2 zz2Var2 = a(bdaVar).b;
                        if (zz2Var2 == null) {
                            qj4.h(bdaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        rk4Var = new rk4(this, fy2Var);
        Object obj2 = rk4Var.f;
        i = rk4Var.n;
        fy2 fy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
