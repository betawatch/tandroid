// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f59 {
    public static final f59 c = new f59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final u6g a = new u6g((byte) 1);

    public final j2a a(Class cls) {
        nb4 nb4Var;
        j2a w;
        Class cls2;
        py5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        j2a j2aVar = (j2a) concurrentHashMap.get(cls);
        if (j2aVar != null) {
            return j2aVar;
        }
        Class cls3 = m2a.a;
        if (!b05.class.isAssignableFrom(cls) && (cls2 = m2a.a) != null && !cls2.isAssignableFrom(cls)) {
            ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        kb9 a = ((yq6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (b05.class.isAssignableFrom(cls)) {
                w = new wc7(m2a.c, ob4.a, a.a);
            } else {
                w4f w4fVar = m2a.b;
                nb4 nb4Var2 = ob4.b;
                if (nb4Var2 == null) {
                    vce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new wc7(w4fVar, nb4Var2, a.a);
            }
        } else if (b05.class.isAssignableFrom(cls)) {
            w = zb7.w(a, ns7.b, de6.b, m2a.c, vs8.F(a.a()) != 1 ? ob4.a : null, dr6.b);
        } else {
            ms7 ms7Var = ns7.a;
            ce6 ce6Var = de6.a;
            w4f w4fVar2 = m2a.b;
            if (vs8.F(a.a()) != 1) {
                nb4 nb4Var3 = ob4.b;
                if (nb4Var3 == null) {
                    vce.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                nb4Var = nb4Var3;
            } else {
                nb4Var = null;
            }
            w = zb7.w(a, ms7Var, ce6Var, w4fVar2, nb4Var, dr6.a);
        }
        j2a j2aVar2 = (j2a) concurrentHashMap.putIfAbsent(cls, w);
        return j2aVar2 != null ? j2aVar2 : w;
    }
}
