// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class q59 {
    public static final q59 c = new q59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rjd a = new rjd((byte) 1);

    public final z2a a(Class cls) {
        sa4 sa4Var;
        z2a w;
        Class cls2;
        wx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        z2a z2aVar = (z2a) concurrentHashMap.get(cls);
        if (z2aVar != null) {
            return z2aVar;
        }
        Class cls3 = c3a.a;
        if (!xy4.class.isAssignableFrom(cls) && (cls2 = c3a.a) != null && !cls2.isAssignableFrom(cls)) {
            ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        ub9 a = ((uq6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (xy4.class.isAssignableFrom(cls)) {
                w = new zc7(c3a.c, ta4.a, a.a);
            } else {
                sjc sjcVar = c3a.b;
                sa4 sa4Var2 = ta4.b;
                if (sa4Var2 == null) {
                    irb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new zc7(sjcVar, sa4Var2, a.a);
            }
        } else if (xy4.class.isAssignableFrom(cls)) {
            w = cc7.w(a, ds7.b, wd6.b, c3a.c, zs8.F(a.a()) != 1 ? ta4.a : null, zq6.b);
        } else {
            cs7 cs7Var = ds7.a;
            vd6 vd6Var = wd6.a;
            sjc sjcVar2 = c3a.b;
            if (zs8.F(a.a()) != 1) {
                sa4 sa4Var3 = ta4.b;
                if (sa4Var3 == null) {
                    irb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                sa4Var = sa4Var3;
            } else {
                sa4Var = null;
            }
            w = cc7.w(a, cs7Var, vd6Var, sjcVar2, sa4Var, zq6.a);
        }
        z2a z2aVar2 = (z2a) concurrentHashMap.putIfAbsent(cls, w);
        return z2aVar2 != null ? z2aVar2 : w;
    }
}
