// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mf3 extends n84 {
    public static final mf3 d;
    public k03 c;

    static {
        int i = dub.c;
        int i2 = dub.d;
        long j = dub.e;
        String str = dub.a;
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
