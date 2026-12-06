// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class o39 {
    public static final o39 c = new o39();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mhd a = new mhd((byte) 1);

    public final h1a a(Class cls) {
        ba4 ba4Var;
        h1a w;
        Class cls2;
        yv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        h1a h1aVar = (h1a) concurrentHashMap.get(cls);
        if (h1aVar != null) {
            return h1aVar;
        }
        Class cls3 = k1a.a;
        if (!hy4.class.isAssignableFrom(cls) && (cls2 = k1a.a) != null && !cls2.isAssignableFrom(cls)) {
            eg6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        x99 a = ((uo6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (hy4.class.isAssignableFrom(cls)) {
                w = new lb7(k1a.c, ca4.a, a.a);
            } else {
                phc phcVar = k1a.b;
                ba4 ba4Var2 = ca4.b;
                if (ba4Var2 == null) {
                    fpb.c("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new lb7(phcVar, ba4Var2, a.a);
            }
        } else if (hy4.class.isAssignableFrom(cls)) {
            w = pa7.w(a, mq7.b, wb6.b, k1a.c, er8.F(a.a()) != 1 ? ca4.a : null, zo6.b);
        } else {
            lq7 lq7Var = mq7.a;
            vb6 vb6Var = wb6.a;
            phc phcVar2 = k1a.b;
            if (er8.F(a.a()) != 1) {
                ba4 ba4Var3 = ca4.b;
                if (ba4Var3 == null) {
                    fpb.c("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ba4Var = ba4Var3;
            } else {
                ba4Var = null;
            }
            w = pa7.w(a, lq7Var, vb6Var, phcVar2, ba4Var, zo6.a);
        }
        h1a h1aVar2 = (h1a) concurrentHashMap.putIfAbsent(cls, w);
        return h1aVar2 != null ? h1aVar2 : w;
    }
}
