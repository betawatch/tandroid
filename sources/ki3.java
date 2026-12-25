// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ki3 extends oc4 {
    public static final ki3 d;
    public p23 c;

    static {
        int i = c3c.c;
        int i2 = c3c.d;
        long j = c3c.e;
        String str = c3c.a;
        ki3 ki3Var = new ki3();
        ki3Var.c = new p23(i, j, str, i2);
        d = ki3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // l23
    public final void d(i23 i23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // l23
    public final String toString() {
        return "Dispatchers.Default";
    }
}
