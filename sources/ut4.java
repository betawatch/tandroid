// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ut4 {
    public final qq4 a;
    public final long b;

    public ut4(qq4 qq4Var, long j) {
        a7i.e("format colorInfo must be set", qq4Var.L != null);
        int i = qq4Var.A;
        a7i.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = qq4Var.B;
        a7i.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = qq4Var;
        this.b = j;
    }
}
