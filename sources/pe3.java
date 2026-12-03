// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pe3 extends p74 {
    public static final pe3 d;
    public qz2 c;

    static {
        int i = vpb.c;
        int i2 = vpb.d;
        long j = vpb.e;
        String str = vpb.a;
        pe3 pe3Var = new pe3();
        pe3Var.c = new qz2(i, j, str, i2);
        d = pe3Var;
    }

    @Override // mz2
    public final void c(jz2 jz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // mz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
