// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class q79 {
    public static final q79 c = new q79();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mnd a = new mnd((byte) 1);

    public final z4a a(Class cls) {
        sa4 sa4Var;
        z4a w;
        Class cls2;
        my5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        z4a z4aVar = (z4a) concurrentHashMap.get(cls);
        if (z4aVar != null) {
            return z4aVar;
        }
        Class cls3 = c5a.a;
        if (!gz4.class.isAssignableFrom(cls) && (cls2 = c5a.a) != null && !cls2.isAssignableFrom(cls)) {
            vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        wd9 a = ((pr6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (gz4.class.isAssignableFrom(cls)) {
                w = new ge7(c5a.c, ta4.a, a.a);
            } else {
                smc smcVar = c5a.b;
                sa4 sa4Var2 = ta4.b;
                if (sa4Var2 == null) {
                    cub.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new ge7(smcVar, sa4Var2, a.a);
            }
        } else if (gz4.class.isAssignableFrom(cls)) {
            w = kd7.w(a, lt7.b, ne6.b, c5a.c, vu8.F(a.a()) != 1 ? ta4.a : null, vr6.b);
        } else {
            kt7 kt7Var = lt7.a;
            me6 me6Var = ne6.a;
            smc smcVar2 = c5a.b;
            if (vu8.F(a.a()) != 1) {
                sa4 sa4Var3 = ta4.b;
                if (sa4Var3 == null) {
                    cub.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                sa4Var = sa4Var3;
            } else {
                sa4Var = null;
            }
            w = kd7.w(a, kt7Var, me6Var, smcVar2, sa4Var, vr6.a);
        }
        z4a z4aVar2 = (z4a) concurrentHashMap.putIfAbsent(cls, w);
        return z4aVar2 != null ? z4aVar2 : w;
    }
}
