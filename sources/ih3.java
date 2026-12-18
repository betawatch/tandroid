// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ih3 extends kb4 {
    public static final ih3 d;
    public p13 c;

    static {
        int i = h2c.c;
        int i2 = h2c.d;
        long j = h2c.e;
        String str = h2c.a;
        ih3 ih3Var = new ih3();
        ih3Var.c = new p13(i, j, str, i2);
        d = ih3Var;
    }

    @Override // l13
    public final void c(i13 i13Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // l13
    public final String toString() {
        return "Dispatchers.Default";
    }
}
