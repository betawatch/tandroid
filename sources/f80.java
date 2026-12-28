// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f80 implements mz7 {
    public static final f80 a = new f80();
    public static final kf4 b = kf4.c("baseAddress");
    public static final kf4 c = kf4.c("size");
    public static final kf4 d = kf4.c("name");
    public static final kf4 e = kf4.c("uuid");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ((za0) g13Var).a);
        za0 za0Var = (za0) g13Var;
        nz7Var.g(c, za0Var.b);
        nz7Var.a(d, za0Var.c);
        String str = za0Var.d;
        nz7Var.a(e, str != null ? str.getBytes(x13.a) : null);
    }
}
