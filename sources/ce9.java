// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ce9 {
    public static final ce9 c = new ce9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mgf a = new mgf((byte) 1);

    public final bca a(Class cls) {
        cf4 cf4Var;
        bca w;
        Class cls2;
        d46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        bca bcaVar = (bca) concurrentHashMap.get(cls);
        if (bcaVar != null) {
            return bcaVar;
        }
        Class cls3 = eca.a;
        if (!c45.class.isAssignableFrom(cls) && (cls2 = eca.a) != null && !cls2.isAssignableFrom(cls)) {
            po6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        lk9 a = ((kx6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (c45.class.isAssignableFrom(cls)) {
                w = new wj7(eca.c, df4.a, a.a);
            } else {
                fee feeVar = eca.b;
                cf4 cf4Var2 = df4.b;
                if (cf4Var2 == null) {
                    dld.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new wj7(feeVar, cf4Var2, a.a);
            }
        } else if (c45.class.isAssignableFrom(cls)) {
            w = aj7.w(a, tz7.b, ik6.b, eca.c, g19.F(a.a()) != 1 ? df4.a : null, qx6.b);
        } else {
            sz7 sz7Var = tz7.a;
            hk6 hk6Var = ik6.a;
            fee feeVar2 = eca.b;
            if (g19.F(a.a()) != 1) {
                cf4 cf4Var3 = df4.b;
                if (cf4Var3 == null) {
                    dld.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                cf4Var = cf4Var3;
            } else {
                cf4Var = null;
            }
            w = aj7.w(a, sz7Var, hk6Var, feeVar2, cf4Var, qx6.a);
        }
        bca bcaVar2 = (bca) concurrentHashMap.putIfAbsent(cls, w);
        return bcaVar2 != null ? bcaVar2 : w;
    }
}
