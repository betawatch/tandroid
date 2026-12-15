// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t70 implements cz7 {
    public static final t70 a = new t70();
    public static final pe4 b = pe4.c("batteryLevel");
    public static final pe4 c = pe4.c("batteryVelocity");
    public static final pe4 d = pe4.c("proximityOn");
    public static final pe4 e = pe4.c("orientation");
    public static final pe4 f = pe4.c("ramUsed");
    public static final pe4 g = pe4.c("diskUsed");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        j23 j23Var = (j23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, ((oa0) j23Var).a);
        oa0 oa0Var = (oa0) j23Var;
        dz7Var.e(c, oa0Var.b);
        dz7Var.d(d, oa0Var.c);
        dz7Var.e(e, oa0Var.d);
        dz7Var.g(f, oa0Var.e);
        dz7Var.g(g, oa0Var.f);
    }
}
