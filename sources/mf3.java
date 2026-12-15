// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mf3 extends n84 {
    public static final mf3 d;
    public k03 c;

    static {
        int i = gub.c;
        int i2 = gub.d;
        long j = gub.e;
        String str = gub.a;
        mf3 mf3Var = new mf3();
        mf3Var.c = new k03(i, j, str, i2);
        d = mf3Var;
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // g03
    public final String toString() {
        return "Dispatchers.Default";
    }
}
