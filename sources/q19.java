// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q19 {
    public static final q19 c = new q19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final dig a = new dig((byte) 1);

    public final gy9 a(Class cls) {
        n94 n94Var;
        gy9 w;
        Class cls2;
        gv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        gy9 gy9Var = (gy9) concurrentHashMap.get(cls);
        if (gy9Var != null) {
            return gy9Var;
        }
        Class cls3 = jy9.a;
        if (!mx4.class.isAssignableFrom(cls) && (cls2 = jy9.a) != null && !cls2.isAssignableFrom(cls)) {
            qf6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        v79 a = ((ao6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (mx4.class.isAssignableFrom(cls)) {
                w = new x97(jy9.c, o94.a, a.a);
            } else {
                sgf sgfVar = jy9.b;
                n94 n94Var2 = o94.b;
                if (n94Var2 == null) {
                    une.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new x97(sgfVar, n94Var2, a.a);
            }
        } else if (mx4.class.isAssignableFrom(cls)) {
            w = b97.w(a, mp7.b, ta6.b, jy9.c, qp8.F(a.a()) != 1 ? o94.a : null, go6.b);
        } else {
            lp7 lp7Var = mp7.a;
            sa6 sa6Var = ta6.a;
            sgf sgfVar2 = jy9.b;
            if (qp8.F(a.a()) != 1) {
                n94 n94Var3 = o94.b;
                if (n94Var3 == null) {
                    une.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                n94Var = n94Var3;
            } else {
                n94Var = null;
            }
            w = b97.w(a, lp7Var, sa6Var, sgfVar2, n94Var, go6.a);
        }
        gy9 gy9Var2 = (gy9) concurrentHashMap.putIfAbsent(cls, w);
        return gy9Var2 != null ? gy9Var2 : w;
    }
}
