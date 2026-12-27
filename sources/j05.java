// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j05 {
    public final cx4 a;
    public final long b;

    public j05(cx4 cx4Var, long j) {
        i4h.e("format colorInfo must be set", cx4Var.L != null);
        int i = cx4Var.A;
        i4h.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = cx4Var.B;
        i4h.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = cx4Var;
        this.b = j;
    }
}
