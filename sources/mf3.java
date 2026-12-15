// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mf3 extends m84 {
    public static final mf3 d;
    public k03 c;

    static {
        int i = aub.c;
        int i2 = aub.d;
        long j = aub.e;
        String str = aub.a;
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
