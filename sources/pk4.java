// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pk4 {
    public static final pk4 a = new pk4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static nk4 a(bea beaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(beaVar);
        if (obj != null) {
            return (nk4) obj;
        }
        oj4.g(beaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(kx2 kx2Var) {
        ok4 ok4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (kx2Var instanceof ok4) {
            ok4Var = (ok4) kx2Var;
            int i2 = ok4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ok4Var.n = i2 - TLObject.FLAG_31;
                Object obj = ok4Var.f;
                i = ok4Var.n;
                kx2 kx2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    e2f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(dn6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = ok4Var.e;
                    linkedHashMap = ok4Var.d;
                    bea beaVar = ok4Var.c;
                    it = ok4Var.b;
                    LinkedHashMap linkedHashMap3 = ok4Var.a;
                    e2f.b(obj);
                    beaVar.getClass();
                    ez2 ez2Var = a(beaVar).b;
                    if (ez2Var == null) {
                        linkedHashMap.put(key, ez2Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        beaVar = (bea) entry.getKey();
                        qq2 qq2Var = new qq2((nk4) entry.getValue(), (byte) 1);
                        ok4Var.a = linkedHashMap;
                        ok4Var.b = it;
                        ok4Var.c = beaVar;
                        ok4Var.d = linkedHashMap;
                        ok4Var.e = key;
                        ok4Var.n = 1;
                        Object c = czd.c(g34.a, new i83(qq2Var, kx2Var2, b2), ok4Var);
                        gy2 gy2Var = gy2.a;
                        if (c == gy2Var) {
                            return gy2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        beaVar.getClass();
                        ez2 ez2Var2 = a(beaVar).b;
                        if (ez2Var2 == null) {
                            oj4.g(beaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        ok4Var = new ok4(this, kx2Var);
        Object obj2 = ok4Var.f;
        i = ok4Var.n;
        kx2 kx2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
