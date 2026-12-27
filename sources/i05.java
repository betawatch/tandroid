// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i05 {
    public final bx4 a;
    public final long b;

    public i05(bx4 bx4Var, long j) {
        v2h.e("format colorInfo must be set", bx4Var.L != null);
        int i = bx4Var.A;
        v2h.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = bx4Var.B;
        v2h.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = bx4Var;
        this.b = j;
    }
}
