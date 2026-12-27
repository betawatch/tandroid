// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cd9 {
    public static final cd9 c = new cd9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xef a = new xef((byte) 1);

    public final cba a(Class cls) {
        bf4 bf4Var;
        cba w;
        Class cls2;
        b46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        cba cbaVar = (cba) concurrentHashMap.get(cls);
        if (cbaVar != null) {
            return cbaVar;
        }
        Class cls3 = fba.a;
        if (!b45.class.isAssignableFrom(cls) && (cls2 = fba.a) != null && !cls2.isAssignableFrom(cls)) {
            no6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        lj9 a = ((ix6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (b45.class.isAssignableFrom(cls)) {
                w = new ij7(fba.c, cf4.a, a.a);
            } else {
                tce tceVar = fba.b;
                bf4 bf4Var2 = cf4.b;
                if (bf4Var2 == null) {
                    ujd.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new ij7(tceVar, bf4Var2, a.a);
            }
        } else if (b45.class.isAssignableFrom(cls)) {
            w = mi7.w(a, fz7.b, gk6.b, fba.c, g09.F(a.a()) != 1 ? cf4.a : null, nx6.b);
        } else {
            ez7 ez7Var = fz7.a;
            fk6 fk6Var = gk6.a;
            tce tceVar2 = fba.b;
            if (g09.F(a.a()) != 1) {
                bf4 bf4Var3 = cf4.b;
                if (bf4Var3 == null) {
                    ujd.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                bf4Var = bf4Var3;
            } else {
                bf4Var = null;
            }
            w = mi7.w(a, ez7Var, fk6Var, tceVar2, bf4Var, nx6.a);
        }
        cba cbaVar2 = (cba) concurrentHashMap.putIfAbsent(cls, w);
        return cbaVar2 != null ? cbaVar2 : w;
    }
}
