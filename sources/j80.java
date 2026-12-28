// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j80 implements mz7 {
    public static final j80 a = new j80();
    public static final kf4 b = kf4.c("name");
    public static final kf4 c = kf4.c("importance");
    public static final kf4 d = kf4.c("frames");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((cb0) k13Var).a);
        cb0 cb0Var = (cb0) k13Var;
        nz7Var.e(c, cb0Var.b);
        nz7Var.a(d, cb0Var.c);
    }
}
