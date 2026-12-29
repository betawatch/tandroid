// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h90 implements s08 {
    public static final h90 a = new h90();
    public static final lf4 b = new lf4("eventsDroppedCount", h50.o(h50.n(w69.class, new hz(1))));
    public static final lf4 c = new lf4("reason", h50.o(h50.n(w69.class, new hz(3))));

    @Override // s64
    public final void a(Object obj, Object obj2) {
        ul6 ul6Var = (ul6) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, ul6Var.a);
        t08Var.a(c, ul6Var.b);
    }
}
