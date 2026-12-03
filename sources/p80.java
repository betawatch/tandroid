// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class p80 implements wv7 {
    public static final p80 a = new p80();
    public static final kd4 b = kd4.c("performance");
    public static final kd4 c = kd4.c("crashlytics");
    public static final kd4 d = kd4.c("sessionSamplingRate");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        s83 s83Var = (s83) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, s83Var.a);
        xv7Var.a(c, s83Var.b);
        xv7Var.f(d, s83Var.c);
    }
}
