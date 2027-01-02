// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g80 implements vt7 {
    public static final g80 a = new g80();
    public static final ob4 b = ob4.c("batteryLevel");
    public static final ob4 c = ob4.c("batteryVelocity");
    public static final ob4 d = ob4.c("proximityOn");
    public static final ob4 e = ob4.c("orientation");
    public static final ob4 f = ob4.c("ramUsed");
    public static final ob4 g = ob4.c("diskUsed");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        az2 az2Var = (az2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ((bb0) az2Var).a);
        bb0 bb0Var = (bb0) az2Var;
        wt7Var.e(c, bb0Var.b);
        wt7Var.d(d, bb0Var.c);
        wt7Var.e(e, bb0Var.d);
        wt7Var.g(f, bb0Var.e);
        wt7Var.g(g, bb0Var.f);
    }
}
