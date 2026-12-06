// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sm4 {
    public static final sm4 a = new sm4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static qm4 a(nha nhaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(nhaVar);
        if (obj != null) {
            return (qm4) obj;
        }
        ql4.g(nhaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(bz2 bz2Var) {
        rm4 rm4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (bz2Var instanceof rm4) {
            rm4Var = (rm4) bz2Var;
            int i2 = rm4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rm4Var.n = i2 - TLObject.FLAG_31;
                Object obj = rm4Var.f;
                i = rm4Var.n;
                bz2 bz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    i6f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(lp6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = rm4Var.e;
                    linkedHashMap = rm4Var.d;
                    nha nhaVar = rm4Var.c;
                    it = rm4Var.b;
                    LinkedHashMap linkedHashMap3 = rm4Var.a;
                    i6f.b(obj);
                    nhaVar.getClass();
                    v03 v03Var = a(nhaVar).b;
                    if (v03Var == null) {
                        linkedHashMap.put(key, v03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        nhaVar = (nha) entry.getKey();
                        bs2 bs2Var = new bs2((qm4) entry.getValue(), (byte) 1);
                        rm4Var.a = linkedHashMap;
                        rm4Var.b = it;
                        rm4Var.c = nhaVar;
                        rm4Var.d = linkedHashMap;
                        rm4Var.e = key;
                        rm4Var.n = 1;
                        Object c = e3e.c(c54.a, new aa3(bs2Var, bz2Var2, b2), rm4Var);
                        xz2 xz2Var = xz2.a;
                        if (c == xz2Var) {
                            return xz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        nhaVar.getClass();
                        v03 v03Var2 = a(nhaVar).b;
                        if (v03Var2 == null) {
                            ql4.g(nhaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        rm4Var = new rm4(this, bz2Var);
        Object obj2 = rm4Var.f;
        i = rm4Var.n;
        bz2 bz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
