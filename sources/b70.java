// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class b70 implements xv7 {
    public static final b70 a = new b70();
    public static final ld4 b = ld4.c("threads");
    public static final ld4 c = ld4.c("exception");
    public static final ld4 d = ld4.c("appExitInfo");
    public static final ld4 e = ld4.c("profilingManagerInfo");
    public static final ld4 f = ld4.c("signal");
    public static final ld4 g = ld4.c("binaries");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((t90) m13Var).a);
        t90 t90Var = (t90) m13Var;
        yv7Var.a(c, t90Var.b);
        yv7Var.a(d, t90Var.c);
        yv7Var.a(e, t90Var.d);
        yv7Var.a(f, t90Var.e);
        yv7Var.a(g, t90Var.f);
    }
}
