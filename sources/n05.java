// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n05 {
    public final gx4 a;
    public final long b;

    public n05(gx4 gx4Var, long j) {
        tjf.e("format colorInfo must be set", gx4Var.L != null);
        int i = gx4Var.A;
        tjf.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = gx4Var.B;
        tjf.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = gx4Var;
        this.b = j;
    }
}
