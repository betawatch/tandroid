// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sd3 extends u64 {
    public static final sd3 d;
    public by2 c;

    static {
        int i = zqe.c;
        int i2 = zqe.d;
        long j = zqe.e;
        String str = zqe.a;
        sd3 sd3Var = new sd3();
        sd3Var.c = new by2(i, j, str, i2);
        d = sd3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // xx2
    public final void d(ux2 ux2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // xx2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
