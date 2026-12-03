// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d70 implements xv7 {
    public static final d70 a = new d70();
    public static final ld4 b = ld4.c("name");
    public static final ld4 c = ld4.c("code");
    public static final ld4 d = ld4.c("address");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        j13 j13Var = (j13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((w90) j13Var).a);
        w90 w90Var = (w90) j13Var;
        yv7Var.a(c, w90Var.b);
        yv7Var.g(d, w90Var.c);
    }
}
