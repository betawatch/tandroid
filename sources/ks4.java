// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ks4 {
    public static final ks4 a = new ks4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static is4 a(eta etaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(etaVar);
        if (obj != null) {
            return (is4) obj;
        }
        jr4.f(etaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(x13 x13Var) {
        js4 js4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (x13Var instanceof js4) {
            js4Var = (js4) x13Var;
            int i2 = js4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                js4Var.n = i2 - TLObject.FLAG_31;
                Object obj = js4Var.f;
                i = js4Var.n;
                x13 x13Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    jmf.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(uy6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = js4Var.e;
                    linkedHashMap = js4Var.d;
                    eta etaVar = js4Var.c;
                    it = js4Var.b;
                    LinkedHashMap linkedHashMap3 = js4Var.a;
                    jmf.b(obj);
                    etaVar.getClass();
                    r33 r33Var = a(etaVar).b;
                    if (r33Var == null) {
                        linkedHashMap.put(key, r33Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        etaVar = (eta) entry.getKey();
                        zu2 zu2Var = new zu2((is4) entry.getValue(), (byte) 1);
                        js4Var.a = linkedHashMap;
                        js4Var.b = it;
                        js4Var.c = etaVar;
                        js4Var.d = linkedHashMap;
                        js4Var.e = key;
                        js4Var.n = 1;
                        Object c = bje.c(v94.a, new bd3(zu2Var, x13Var2, b2), js4Var);
                        t23 t23Var = t23.a;
                        if (c == t23Var) {
                            return t23Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        etaVar.getClass();
                        r33 r33Var2 = a(etaVar).b;
                        if (r33Var2 == null) {
                            jr4.f(etaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        js4Var = new js4(this, x13Var);
        Object obj2 = js4Var.f;
        i = js4Var.n;
        x13 x13Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
