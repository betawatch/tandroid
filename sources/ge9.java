// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ge9 {
    public static final ge9 c = new ge9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fxd a = new fxd((byte) 1);

    public final jca a(Class cls) {
        jf4 jf4Var;
        jca w;
        Class cls2;
        l46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        jca jcaVar = (jca) concurrentHashMap.get(cls);
        if (jcaVar != null) {
            return jcaVar;
        }
        Class cls3 = mca.a;
        if (!h45.class.isAssignableFrom(cls) && (cls2 = mca.a) != null && !cls2.isAssignableFrom(cls)) {
            wo6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        rk9 a = ((rx6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (h45.class.isAssignableFrom(cls)) {
                w = new gk7(mca.c, kf4.a, a.a);
            } else {
                bvc bvcVar = mca.b;
                jf4 jf4Var2 = kf4.b;
                if (jf4Var2 == null) {
                    w5c.h("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new gk7(bvcVar, jf4Var2, a.a);
            }
        } else if (h45.class.isAssignableFrom(cls)) {
            w = jj7.w(a, xz7.b, ok6.b, mca.c, j19.F(a.a()) != 1 ? kf4.a : null, xx6.b);
        } else {
            wz7 wz7Var = xz7.a;
            nk6 nk6Var = ok6.a;
            bvc bvcVar2 = mca.b;
            if (j19.F(a.a()) != 1) {
                jf4 jf4Var3 = kf4.b;
                if (jf4Var3 == null) {
                    w5c.h("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                jf4Var = jf4Var3;
            } else {
                jf4Var = null;
            }
            w = jj7.w(a, wz7Var, nk6Var, bvcVar2, jf4Var, xx6.a);
        }
        jca jcaVar2 = (jca) concurrentHashMap.putIfAbsent(cls, w);
        return jcaVar2 != null ? jcaVar2 : w;
    }
}
