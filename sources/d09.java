// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d09 {
    public static final d09 c = new d09();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pdd a = new pdd((byte) 1);

    public final wx9 a(Class cls) {
        h84 h84Var;
        wx9 w;
        Class cls2;
        st5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        wx9 wx9Var = (wx9) concurrentHashMap.get(cls);
        if (wx9Var != null) {
            return wx9Var;
        }
        Class cls3 = zx9.a;
        if (!bw4.class.isAssignableFrom(cls) && (cls2 = zx9.a) != null && !cls2.isAssignableFrom(cls)) {
            wd6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        j69 a = ((mm6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (bw4.class.isAssignableFrom(cls)) {
                w = new a97(zx9.c, i84.a, a.a);
            } else {
                rdc rdcVar = zx9.b;
                h84 h84Var2 = i84.b;
                if (h84Var2 == null) {
                    llb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new a97(rdcVar, h84Var2, a.a);
            }
        } else if (bw4.class.isAssignableFrom(cls)) {
            w = e87.w(a, go7.b, o96.b, zx9.c, tn8.F(a.a()) != 1 ? i84.a : null, rm6.b);
        } else {
            fo7 fo7Var = go7.a;
            n96 n96Var = o96.a;
            rdc rdcVar2 = zx9.b;
            if (tn8.F(a.a()) != 1) {
                h84 h84Var3 = i84.b;
                if (h84Var3 == null) {
                    llb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                h84Var = h84Var3;
            } else {
                h84Var = null;
            }
            w = e87.w(a, fo7Var, n96Var, rdcVar2, h84Var, rm6.a);
        }
        wx9 wx9Var2 = (wx9) concurrentHashMap.putIfAbsent(cls, w);
        return wx9Var2 != null ? wx9Var2 : w;
    }
}
