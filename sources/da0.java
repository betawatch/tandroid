// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class da0 implements t68 {
    public static final da0 a = new da0();
    public static final cj4 b = new cj4("currentCacheSizeBytes", w50.o(w50.n(be9.class, new wz(1))));
    public static final cj4 c = new cj4("maxCacheSizeBytes", w50.o(w50.n(be9.class, new wz(2))));

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        mob mobVar = (mob) obj;
        u68 u68Var = (u68) obj2;
        u68Var.g(b, mobVar.a);
        u68Var.g(c, mobVar.b);
    }
}
