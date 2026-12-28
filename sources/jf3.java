// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jf3 extends u84 {
    public static final jf3 d;
    public oz2 c;

    static {
        int i = bfe.c;
        int i2 = bfe.d;
        long j = bfe.e;
        String str = bfe.a;
        jf3 jf3Var = new jf3();
        jf3Var.c = new oz2(i, j, str, i2);
        d = jf3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kz2
    public final void d(hz2 hz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // kz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
