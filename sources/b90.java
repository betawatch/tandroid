// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b90 implements iz7 {
    public static final b90 a = new b90();
    public static final se4 b = se4.c("performance");
    public static final se4 c = se4.c("crashlytics");
    public static final se4 d = se4.c("sessionSamplingRate");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        o93 o93Var = (o93) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, o93Var.a);
        jz7Var.a(c, o93Var.b);
        jz7Var.f(d, o93Var.c);
    }
}
