// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n90 implements s08 {
    public static final n90 a = new n90();
    public static final lf4 b = new lf4("currentCacheSizeBytes", h50.o(h50.n(w69.class, new hz(1))));
    public static final lf4 c = new lf4("maxCacheSizeBytes", h50.o(h50.n(w69.class, new hz(2))));

    @Override // s64
    public final void a(Object obj, Object obj2) {
        web webVar = (web) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, webVar.a);
        t08Var.g(c, webVar.b);
    }
}
