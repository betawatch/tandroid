// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class o49 {
    public static final o49 c = new o49();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xhd a = new xhd((byte) 1);

    public final t1a a(Class cls) {
        ea4 ea4Var;
        t1a w;
        Class cls2;
        ax5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        t1a t1aVar = (t1a) concurrentHashMap.get(cls);
        if (t1aVar != null) {
            return t1aVar;
        }
        Class cls3 = w1a.a;
        if (!jy4.class.isAssignableFrom(cls) && (cls2 = w1a.a) != null && !cls2.isAssignableFrom(cls)) {
            ih6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        ta9 a = ((aq6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (jy4.class.isAssignableFrom(cls)) {
                w = new ec7(w1a.c, fa4.a, a.a);
            } else {
                zhc zhcVar = w1a.b;
                ea4 ea4Var2 = fa4.b;
                if (ea4Var2 == null) {
                    xpb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new ec7(zhcVar, ea4Var2, a.a);
            }
        } else if (jy4.class.isAssignableFrom(cls)) {
            w = ib7.w(a, hr7.b, ad6.b, w1a.c, zr8.F(a.a()) != 1 ? fa4.a : null, fq6.b);
        } else {
            gr7 gr7Var = hr7.a;
            zc6 zc6Var = ad6.a;
            zhc zhcVar2 = w1a.b;
            if (zr8.F(a.a()) != 1) {
                ea4 ea4Var3 = fa4.b;
                if (ea4Var3 == null) {
                    xpb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ea4Var = ea4Var3;
            } else {
                ea4Var = null;
            }
            w = ib7.w(a, gr7Var, zc6Var, zhcVar2, ea4Var, fq6.a);
        }
        t1a t1aVar2 = (t1a) concurrentHashMap.putIfAbsent(cls, w);
        return t1aVar2 != null ? t1aVar2 : w;
    }
}
