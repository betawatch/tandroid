// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class is4 {
    public static final is4 a = new is4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static gs4 a(esa esaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(esaVar);
        if (obj != null) {
            return (gs4) obj;
        }
        hr4.e(esaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(v13 v13Var) {
        hs4 hs4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (v13Var instanceof hs4) {
            hs4Var = (hs4) v13Var;
            int i2 = hs4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hs4Var.n = i2 - TLObject.FLAG_31;
                Object obj = hs4Var.f;
                i = hs4Var.n;
                v13 v13Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    blf.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fy6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = hs4Var.e;
                    linkedHashMap = hs4Var.d;
                    esa esaVar = hs4Var.c;
                    it = hs4Var.b;
                    LinkedHashMap linkedHashMap3 = hs4Var.a;
                    blf.b(obj);
                    esaVar.getClass();
                    p33 p33Var = a(esaVar).b;
                    if (p33Var == null) {
                        linkedHashMap.put(key, p33Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        esaVar = (esa) entry.getKey();
                        xu2 xu2Var = new xu2((gs4) entry.getValue(), (byte) 1);
                        hs4Var.a = linkedHashMap;
                        hs4Var.b = it;
                        hs4Var.c = esaVar;
                        hs4Var.d = linkedHashMap;
                        hs4Var.e = key;
                        hs4Var.n = 1;
                        Object c = the.c(t94.a, new zc3(xu2Var, v13Var2, b2), hs4Var);
                        r23 r23Var = r23.a;
                        if (c == r23Var) {
                            return r23Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        esaVar.getClass();
                        p33 p33Var2 = a(esaVar).b;
                        if (p33Var2 == null) {
                            hr4.e(esaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        hs4Var = new hs4(this, v13Var);
        Object obj2 = hs4Var.f;
        i = hs4Var.n;
        v13 v13Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
