// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kk4 {
    public static final kk4 a = new kk4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static ik4 a(vca vcaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(vcaVar);
        if (obj != null) {
            return (ik4) obj;
        }
        uj4.i(vcaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(ix2 ix2Var) {
        jk4 jk4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (ix2Var instanceof jk4) {
            jk4Var = (jk4) ix2Var;
            int i2 = jk4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jk4Var.n = i2 - TLObject.FLAG_31;
                Object obj = jk4Var.f;
                i = jk4Var.n;
                ix2 ix2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    k0f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(zl6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = jk4Var.e;
                    linkedHashMap = jk4Var.d;
                    vca vcaVar = jk4Var.c;
                    it = jk4Var.b;
                    LinkedHashMap linkedHashMap3 = jk4Var.a;
                    k0f.b(obj);
                    vcaVar.getClass();
                    cz2 cz2Var = a(vcaVar).b;
                    if (cz2Var == null) {
                        linkedHashMap.put(key, cz2Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        vcaVar = (vca) entry.getKey();
                        pq2 pq2Var = new pq2((ik4) entry.getValue(), (byte) 1);
                        jk4Var.a = linkedHashMap;
                        jk4Var.b = it;
                        jk4Var.c = vcaVar;
                        jk4Var.d = linkedHashMap;
                        jk4Var.e = key;
                        jk4Var.n = 1;
                        Object c = cxd.c(d34.a, new f83(pq2Var, ix2Var2, b2), jk4Var);
                        ey2 ey2Var = ey2.a;
                        if (c == ey2Var) {
                            return ey2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        vcaVar.getClass();
                        cz2 cz2Var2 = a(vcaVar).b;
                        if (cz2Var2 == null) {
                            uj4.i(vcaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        jk4Var = new jk4(this, ix2Var);
        Object obj2 = jk4Var.f;
        i = jk4Var.n;
        ix2 ix2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
