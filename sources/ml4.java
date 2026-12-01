// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ml4 {
    public static final ml4 a = new ml4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static kl4 a(ffa ffaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ffaVar);
        if (obj != null) {
            return (kl4) obj;
        }
        kk4.g(ffaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(dy2 dy2Var) {
        ll4 ll4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (dy2Var instanceof ll4) {
            ll4Var = (ll4) dy2Var;
            int i2 = ll4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ll4Var.n = i2 - TLObject.FLAG_31;
                Object obj = ll4Var.f;
                i = ll4Var.n;
                dy2 dy2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    l3f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(bo6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = ll4Var.e;
                    linkedHashMap = ll4Var.d;
                    ffa ffaVar = ll4Var.c;
                    it = ll4Var.b;
                    LinkedHashMap linkedHashMap3 = ll4Var.a;
                    l3f.b(obj);
                    ffaVar.getClass();
                    xz2 xz2Var = a(ffaVar).b;
                    if (xz2Var == null) {
                        linkedHashMap.put(key, xz2Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        ffaVar = (ffa) entry.getKey();
                        jr2 jr2Var = new jr2((kl4) entry.getValue(), (byte) 1);
                        ll4Var.a = linkedHashMap;
                        ll4Var.b = it;
                        ll4Var.c = ffaVar;
                        ll4Var.d = linkedHashMap;
                        ll4Var.e = key;
                        ll4Var.n = 1;
                        Object c = j0e.c(d44.a, new c93(jr2Var, dy2Var2, b2), ll4Var);
                        zy2 zy2Var = zy2.a;
                        if (c == zy2Var) {
                            return zy2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        ffaVar.getClass();
                        xz2 xz2Var2 = a(ffaVar).b;
                        if (xz2Var2 == null) {
                            kk4.g(ffaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        ll4Var = new ll4(this, dy2Var);
        Object obj2 = ll4Var.f;
        i = ll4Var.n;
        dy2 dy2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
