// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class f39 {
    public static final f39 c = new f39();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ghd a = new ghd((byte) 1);

    public final w0a a(Class cls) {
        x94 x94Var;
        w0a w;
        Class cls2;
        tv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        w0a w0aVar = (w0a) concurrentHashMap.get(cls);
        if (w0aVar != null) {
            return w0aVar;
        }
        Class cls3 = z0a.a;
        if (!by4.class.isAssignableFrom(cls) && (cls2 = z0a.a) != null && !cls2.isAssignableFrom(cls)) {
            zf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        o99 a = ((oo6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (by4.class.isAssignableFrom(cls)) {
                w = new fb7(z0a.c, y94.a, a.a);
            } else {
                ihc ihcVar = z0a.b;
                x94 x94Var2 = y94.b;
                if (x94Var2 == null) {
                    xob.c("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new fb7(ihcVar, x94Var2, a.a);
            }
        } else if (by4.class.isAssignableFrom(cls)) {
            w = ja7.w(a, gq7.b, rb6.b, z0a.c, xq8.F(a.a()) != 1 ? y94.a : null, to6.b);
        } else {
            fq7 fq7Var = gq7.a;
            qb6 qb6Var = rb6.a;
            ihc ihcVar2 = z0a.b;
            if (xq8.F(a.a()) != 1) {
                x94 x94Var3 = y94.b;
                if (x94Var3 == null) {
                    xob.c("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                x94Var = x94Var3;
            } else {
                x94Var = null;
            }
            w = ja7.w(a, fq7Var, qb6Var, ihcVar2, x94Var, to6.a);
        }
        w0a w0aVar2 = (w0a) concurrentHashMap.putIfAbsent(cls, w);
        return w0aVar2 != null ? w0aVar2 : w;
    }
}
