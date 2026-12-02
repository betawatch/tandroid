// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class h19 {
    public static final h19 c = new h19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sed a = new sed((byte) 1);

    public final zy9 a(Class cls) {
        c94 c94Var;
        zy9 w;
        Class cls2;
        pu5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        zy9 zy9Var = (zy9) concurrentHashMap.get(cls);
        if (zy9Var != null) {
            return zy9Var;
        }
        Class cls3 = cz9.a;
        if (!xw4.class.isAssignableFrom(cls) && (cls2 = cz9.a) != null && !cls2.isAssignableFrom(cls)) {
            te6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        n79 a = ((jn6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (xw4.class.isAssignableFrom(cls)) {
                w = new aa7(cz9.c, d94.a, a.a);
            } else {
                yec yecVar = cz9.b;
                c94 c94Var2 = d94.b;
                if (c94Var2 == null) {
                    rmb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new aa7(yecVar, c94Var2, a.a);
            }
        } else if (xw4.class.isAssignableFrom(cls)) {
            w = e97.w(a, gp7.b, ma6.b, cz9.c, zo8.F(a.a()) != 1 ? d94.a : null, on6.b);
        } else {
            fp7 fp7Var = gp7.a;
            la6 la6Var = ma6.a;
            yec yecVar2 = cz9.b;
            if (zo8.F(a.a()) != 1) {
                c94 c94Var3 = d94.b;
                if (c94Var3 == null) {
                    rmb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                c94Var = c94Var3;
            } else {
                c94Var = null;
            }
            w = e97.w(a, fp7Var, la6Var, yecVar2, c94Var, on6.a);
        }
        zy9 zy9Var2 = (zy9) concurrentHashMap.putIfAbsent(cls, w);
        return zy9Var2 != null ? zy9Var2 : w;
    }
}
