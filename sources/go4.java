// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class go4 {
    public static final go4 a = new go4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static eo4 a(oia oiaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(oiaVar);
        if (obj != null) {
            return (eo4) obj;
        }
        fn4.e(oiaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(uy2 uy2Var) {
        fo4 fo4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (uy2Var instanceof fo4) {
            fo4Var = (fo4) uy2Var;
            int i2 = fo4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fo4Var.n = i2 - TLObject.FLAG_31;
                Object obj = fo4Var.f;
                i = fo4Var.n;
                uy2 uy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    gwh.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(pr6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = fo4Var.e;
                    linkedHashMap = fo4Var.d;
                    oia oiaVar = fo4Var.c;
                    it = fo4Var.b;
                    LinkedHashMap linkedHashMap3 = fo4Var.a;
                    gwh.b(obj);
                    oiaVar.getClass();
                    o03 o03Var = a(oiaVar).b;
                    if (o03Var == null) {
                        linkedHashMap.put(key, o03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        oiaVar = (oia) entry.getKey();
                        cs2 cs2Var = new cs2((eo4) entry.getValue(), (byte) 1);
                        fo4Var.a = linkedHashMap;
                        fo4Var.b = it;
                        fo4Var.c = oiaVar;
                        fo4Var.d = linkedHashMap;
                        fo4Var.e = key;
                        fo4Var.n = 1;
                        Object c = atg.c(z54.a, new w93(cs2Var, uy2Var2, b2), fo4Var);
                        qz2 qz2Var = qz2.a;
                        if (c == qz2Var) {
                            return qz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        oiaVar.getClass();
                        o03 o03Var2 = a(oiaVar).b;
                        if (o03Var2 == null) {
                            fn4.e(oiaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        fo4Var = new fo4(this, uy2Var);
        Object obj2 = fo4Var.f;
        i = fo4Var.n;
        uy2 uy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
