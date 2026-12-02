// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
