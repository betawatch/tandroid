// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jw4 {
    public final dt4 a;
    public final long b;

    public jw4(dt4 dt4Var, long j) {
        evh.e("format colorInfo must be set", dt4Var.L != null);
        int i = dt4Var.A;
        evh.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = dt4Var.B;
        evh.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = dt4Var;
        this.b = j;
    }
}
