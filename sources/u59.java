// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u59 {
    public static final u59 c = new u59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ckd a = new ckd((byte) 1);

    public final d3a a(Class cls) {
        va4 va4Var;
        d3a w;
        Class cls2;
        zx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        d3a d3aVar = (d3a) concurrentHashMap.get(cls);
        if (d3aVar != null) {
            return d3aVar;
        }
        Class cls3 = g3a.a;
        if (!az4.class.isAssignableFrom(cls) && (cls2 = g3a.a) != null && !cls2.isAssignableFrom(cls)) {
            hi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        yb9 a = ((xq6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (az4.class.isAssignableFrom(cls)) {
                w = new dd7(g3a.c, wa4.a, a.a);
            } else {
                bkc bkcVar = g3a.b;
                va4 va4Var2 = wa4.b;
                if (va4Var2 == null) {
                    trb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new dd7(bkcVar, va4Var2, a.a);
            }
        } else if (az4.class.isAssignableFrom(cls)) {
            w = hc7.w(a, hs7.b, zd6.b, g3a.c, dt8.F(a.a()) != 1 ? wa4.a : null, cr6.b);
        } else {
            gs7 gs7Var = hs7.a;
            yd6 yd6Var = zd6.a;
            bkc bkcVar2 = g3a.b;
            if (dt8.F(a.a()) != 1) {
                va4 va4Var3 = wa4.b;
                if (va4Var3 == null) {
                    trb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                va4Var = va4Var3;
            } else {
                va4Var = null;
            }
            w = hc7.w(a, gs7Var, yd6Var, bkcVar2, va4Var, cr6.a);
        }
        d3a d3aVar2 = (d3a) concurrentHashMap.putIfAbsent(cls, w);
        return d3aVar2 != null ? d3aVar2 : w;
    }
}
