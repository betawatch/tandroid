// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s70 implements mz7 {
    public static final s70 a = new s70();
    public static final kf4 b = kf4.c("arch");
    public static final kf4 c = kf4.c("libraryName");
    public static final kf4 d = kf4.c("buildId");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        w03 w03Var = (w03) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((ia0) w03Var).a);
        ia0 ia0Var = (ia0) w03Var;
        nz7Var.a(c, ia0Var.b);
        nz7Var.a(d, ia0Var.c);
    }
}
