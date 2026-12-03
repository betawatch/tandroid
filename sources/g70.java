// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class g70 implements xv7 {
    public static final g70 a = new g70();
    public static final ld4 b = ld4.c("processName");
    public static final ld4 c = ld4.c("pid");
    public static final ld4 d = ld4.c("importance");
    public static final ld4 e = ld4.c("defaultProcess");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        n13 n13Var = (n13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((aa0) n13Var).a);
        aa0 aa0Var = (aa0) n13Var;
        yv7Var.e(c, aa0Var.b);
        yv7Var.e(d, aa0Var.c);
        yv7Var.d(e, aa0Var.d);
    }
}
