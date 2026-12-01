// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g19 {
    public static final g19 c = new g19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final red a = new red((byte) 1);

    public final yy9 a(Class cls) {
        d94 d94Var;
        yy9 w;
        Class cls2;
        qu5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        yy9 yy9Var = (yy9) concurrentHashMap.get(cls);
        if (yy9Var != null) {
            return yy9Var;
        }
        Class cls3 = bz9.a;
        if (!yw4.class.isAssignableFrom(cls) && (cls2 = bz9.a) != null && !cls2.isAssignableFrom(cls)) {
            ue6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        l79 a = ((kn6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (yw4.class.isAssignableFrom(cls)) {
                w = new ba7(bz9.c, e94.a, a.a);
            } else {
                wec wecVar = bz9.b;
                d94 d94Var2 = e94.b;
                if (d94Var2 == null) {
                    qmb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new ba7(wecVar, d94Var2, a.a);
            }
        } else if (yw4.class.isAssignableFrom(cls)) {
            w = f97.w(a, gp7.b, ma6.b, bz9.c, yo8.F(a.a()) != 1 ? e94.a : null, pn6.b);
        } else {
            fp7 fp7Var = gp7.a;
            la6 la6Var = ma6.a;
            wec wecVar2 = bz9.b;
            if (yo8.F(a.a()) != 1) {
                d94 d94Var3 = e94.b;
                if (d94Var3 == null) {
                    qmb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                d94Var = d94Var3;
            } else {
                d94Var = null;
            }
            w = f97.w(a, fp7Var, la6Var, wecVar2, d94Var, pn6.a);
        }
        yy9 yy9Var2 = (yy9) concurrentHashMap.putIfAbsent(cls, w);
        return yy9Var2 != null ? yy9Var2 : w;
    }
}
