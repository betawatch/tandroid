// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hy8 {
    public static final hy8 c = new hy8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final yhg a = new yhg((byte) 1);

    public final yt9 a(Class cls) {
        v74 v74Var;
        yt9 w;
        Class cls2;
        ht5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        yt9 yt9Var = (yt9) concurrentHashMap.get(cls);
        if (yt9Var != null) {
            return yt9Var;
        }
        Class cls3 = bu9.a;
        if (!sv4.class.isAssignableFrom(cls) && (cls2 = bu9.a) != null && !cls2.isAssignableFrom(cls)) {
            ld6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        h49 a = ((vl6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (sv4.class.isAssignableFrom(cls)) {
                w = new i77(bu9.c, w74.a, a.a);
            } else {
                rgf rgfVar = bu9.b;
                v74 v74Var2 = w74.b;
                if (v74Var2 == null) {
                    fce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new i77(rgfVar, v74Var2, a.a);
            }
        } else if (sv4.class.isAssignableFrom(cls)) {
            w = n67.w(a, zm7.b, q86.b, bu9.c, qm8.F(a.a()) != 1 ? w74.a : null, bm6.b);
        } else {
            ym7 ym7Var = zm7.a;
            p86 p86Var = q86.a;
            rgf rgfVar2 = bu9.b;
            if (qm8.F(a.a()) != 1) {
                v74 v74Var3 = w74.b;
                if (v74Var3 == null) {
                    fce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                v74Var = v74Var3;
            } else {
                v74Var = null;
            }
            w = n67.w(a, ym7Var, p86Var, rgfVar2, v74Var, bm6.a);
        }
        yt9 yt9Var2 = (yt9) concurrentHashMap.putIfAbsent(cls, w);
        return yt9Var2 != null ? yt9Var2 : w;
    }
}
