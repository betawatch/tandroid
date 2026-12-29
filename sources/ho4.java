// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ho4 {
    public static final ho4 a = new ho4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static fo4 a(ika ikaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ikaVar);
        if (obj != null) {
            return (fo4) obj;
        }
        gn4.f(ikaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
        go4 go4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (wy2Var instanceof go4) {
            go4Var = (go4) wy2Var;
            int i2 = go4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                go4Var.n = i2 - TLObject.FLAG_31;
                Object obj = go4Var.f;
                i = go4Var.n;
                wy2 wy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    wzh.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ws6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = go4Var.e;
                    linkedHashMap = go4Var.d;
                    ika ikaVar = go4Var.c;
                    it = go4Var.b;
                    LinkedHashMap linkedHashMap3 = go4Var.a;
                    wzh.b(obj);
                    ikaVar.getClass();
                    q03 q03Var = a(ikaVar).b;
                    if (q03Var == null) {
                        linkedHashMap.put(key, q03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        ikaVar = (ika) entry.getKey();
                        ds2 ds2Var = new ds2((fo4) entry.getValue(), (byte) 1);
                        go4Var.a = linkedHashMap;
                        go4Var.b = it;
                        go4Var.c = ikaVar;
                        go4Var.d = linkedHashMap;
                        go4Var.e = key;
                        go4Var.n = 1;
                        Object c = uwg.c(a64.a, new x93(ds2Var, wy2Var2, b2), go4Var);
                        sz2 sz2Var = sz2.a;
                        if (c == sz2Var) {
                            return sz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        ikaVar.getClass();
                        q03 q03Var2 = a(ikaVar).b;
                        if (q03Var2 == null) {
                            gn4.f(ikaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        go4Var = new go4(this, wy2Var);
        Object obj2 = go4Var.f;
        i = go4Var.n;
        wy2 wy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
