// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p80 implements xv7 {
    public static final p80 a = new p80();
    public static final ld4 b = ld4.c("performance");
    public static final ld4 c = ld4.c("crashlytics");
    public static final ld4 d = ld4.c("sessionSamplingRate");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        s83 s83Var = (s83) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, s83Var.a);
        yv7Var.a(c, s83Var.b);
        yv7Var.f(d, s83Var.c);
    }
}
