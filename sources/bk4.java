// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bk4 {
    public static final bk4 a = new bk4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static zj4 a(n9a n9aVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(n9aVar);
        if (obj != null) {
            return (zj4) obj;
        }
        zi4.f(n9aVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(iw2 iw2Var) {
        ak4 ak4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (iw2Var instanceof ak4) {
            ak4Var = (ak4) iw2Var;
            int i2 = ak4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ak4Var.n = i2 - TLObject.FLAG_31;
                Object obj = ak4Var.f;
                i = ak4Var.n;
                iw2 iw2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    d8i.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(vm6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = ak4Var.e;
                    linkedHashMap = ak4Var.d;
                    n9a n9aVar = ak4Var.c;
                    it = ak4Var.b;
                    LinkedHashMap linkedHashMap3 = ak4Var.a;
                    d8i.b(obj);
                    n9aVar.getClass();
                    by2 by2Var = a(n9aVar).b;
                    if (by2Var == null) {
                        linkedHashMap.put(key, by2Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        n9aVar = (n9a) entry.getKey();
                        rp2 rp2Var = new rp2((zj4) entry.getValue(), (byte) 1);
                        ak4Var.a = linkedHashMap;
                        ak4Var.b = it;
                        ak4Var.c = n9aVar;
                        ak4Var.d = linkedHashMap;
                        ak4Var.e = key;
                        ak4Var.n = 1;
                        Object c = v4h.c(j24.a, new e73(rp2Var, iw2Var2, b2), ak4Var);
                        dx2 dx2Var = dx2.a;
                        if (c == dx2Var) {
                            return dx2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        n9aVar.getClass();
                        by2 by2Var2 = a(n9aVar).b;
                        if (by2Var2 == null) {
                            zi4.f(n9aVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        ak4Var = new ak4(this, iw2Var);
        Object obj2 = ak4Var.f;
        i = ak4Var.n;
        iw2 iw2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
