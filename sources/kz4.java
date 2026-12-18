// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kz4 {
    public final ew4 a;
    public final long b;

    public kz4(ew4 ew4Var, long j) {
        nif.e("format colorInfo must be set", ew4Var.L != null);
        int i = ew4Var.A;
        nif.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = ew4Var.B;
        nif.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = ew4Var;
        this.b = j;
    }
}
