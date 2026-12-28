// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i80 implements mz7 {
    public static final i80 a = new i80();
    public static final kf4 b = kf4.c("name");
    public static final kf4 c = kf4.c("code");
    public static final kf4 d = kf4.c("address");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((bb0) i13Var).a);
        bb0 bb0Var = (bb0) i13Var;
        nz7Var.a(c, bb0Var.b);
        nz7Var.g(d, bb0Var.c);
    }
}
