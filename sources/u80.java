// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class u80 implements m08 {
    public static final u80 a = new u80();
    public static final pe4 b = new pe4("currentCacheSizeBytes", o40.o(o40.n(p79.class, new ty(1))));
    public static final pe4 c = new pe4("maxCacheSizeBytes", o40.o(o40.n(p79.class, new ty(2))));

    @Override // k64
    public final void a(Object obj, Object obj2) {
        ygb ygbVar = (ygb) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ygbVar.a);
        n08Var.g(c, ygbVar.b);
    }
}
