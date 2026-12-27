// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bs4 {
    public static final bs4 a = new bs4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static zr4 a(xra xraVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(xraVar);
        if (obj != null) {
            return (zr4) obj;
        }
        zq4.e(xraVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(o13 o13Var) {
        as4 as4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (o13Var instanceof as4) {
            as4Var = (as4) o13Var;
            int i2 = as4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                as4Var.n = i2 - TLObject.FLAG_31;
                Object obj = as4Var.f;
                i = as4Var.n;
                o13 o13Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    c4h.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(zx6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = as4Var.e;
                    linkedHashMap = as4Var.d;
                    xra xraVar = as4Var.c;
                    it = as4Var.b;
                    LinkedHashMap linkedHashMap3 = as4Var.a;
                    c4h.b(obj);
                    xraVar.getClass();
                    i33 i33Var = a(xraVar).b;
                    if (i33Var == null) {
                        linkedHashMap.put(key, i33Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        xraVar = (xra) entry.getKey();
                        qu2 qu2Var = new qu2((zr4) entry.getValue(), (byte) 1);
                        as4Var.a = linkedHashMap;
                        as4Var.b = it;
                        as4Var.c = xraVar;
                        as4Var.d = linkedHashMap;
                        as4Var.e = key;
                        as4Var.n = 1;
                        Object c = z0g.c(o94.a, new sc3(qu2Var, o13Var2, b2), as4Var);
                        k23 k23Var = k23.a;
                        if (c == k23Var) {
                            return k23Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        xraVar.getClass();
                        i33 i33Var2 = a(xraVar).b;
                        if (i33Var2 == null) {
                            zq4.e(xraVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        as4Var = new as4(this, o13Var);
        Object obj2 = as4Var.f;
        i = as4Var.n;
        o13 o13Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
