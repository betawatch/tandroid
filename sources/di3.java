// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class di3 extends jc4 {
    public static final di3 d;
    public j23 c;

    static {
        int i = nnd.c;
        int i2 = nnd.d;
        long j = nnd.e;
        String str = nnd.a;
        di3 di3Var = new di3();
        di3Var.c = new j23(i, j, str, i2);
        d = di3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // f23
    public final void d(c23 c23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // f23
    public final String toString() {
        return "Dispatchers.Default";
    }
}
