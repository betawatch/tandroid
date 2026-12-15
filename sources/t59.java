// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class t59 {
    public static final t59 c = new t59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final akd a = new akd((byte) 1);

    public final c3a a(Class cls) {
        ua4 ua4Var;
        c3a w;
        Class cls2;
        yx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        c3a c3aVar = (c3a) concurrentHashMap.get(cls);
        if (c3aVar != null) {
            return c3aVar;
        }
        Class cls3 = f3a.a;
        if (!zy4.class.isAssignableFrom(cls) && (cls2 = f3a.a) != null && !cls2.isAssignableFrom(cls)) {
            gi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        xb9 a = ((wq6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (zy4.class.isAssignableFrom(cls)) {
                w = new cd7(f3a.c, va4.a, a.a);
            } else {
                zjc zjcVar = f3a.b;
                ua4 ua4Var2 = va4.b;
                if (ua4Var2 == null) {
                    prb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new cd7(zjcVar, ua4Var2, a.a);
            }
        } else if (zy4.class.isAssignableFrom(cls)) {
            w = gc7.w(a, gs7.b, yd6.b, f3a.c, ct8.F(a.a()) != 1 ? va4.a : null, br6.b);
        } else {
            fs7 fs7Var = gs7.a;
            xd6 xd6Var = yd6.a;
            zjc zjcVar2 = f3a.b;
            if (ct8.F(a.a()) != 1) {
                ua4 ua4Var3 = va4.b;
                if (ua4Var3 == null) {
                    prb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ua4Var = ua4Var3;
            } else {
                ua4Var = null;
            }
            w = gc7.w(a, fs7Var, xd6Var, zjcVar2, ua4Var, br6.a);
        }
        c3a c3aVar2 = (c3a) concurrentHashMap.putIfAbsent(cls, w);
        return c3aVar2 != null ? c3aVar2 : w;
    }
}
