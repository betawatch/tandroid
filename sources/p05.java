// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p05 {
    public final ix4 a;
    public final long b;

    public p05(ix4 ix4Var, long j) {
        alf.e("format colorInfo must be set", ix4Var.L != null);
        int i = ix4Var.A;
        alf.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = ix4Var.B;
        alf.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = ix4Var;
        this.b = j;
    }
}
