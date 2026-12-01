// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class t60 implements hv7 {
    public static final t60 a = new t60();
    public static final pc4 b = pc4.c("processName");
    public static final pc4 c = pc4.c("pid");
    public static final pc4 d = pc4.c("importance");
    public static final pc4 e = pc4.c("defaultProcess");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        u03 u03Var = (u03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ((n90) u03Var).a);
        n90 n90Var = (n90) u03Var;
        iv7Var.e(c, n90Var.b);
        iv7Var.e(d, n90Var.c);
        iv7Var.d(e, n90Var.d);
    }
}
