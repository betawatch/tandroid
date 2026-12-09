// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class af3 extends x74 {
    public static final af3 d;
    public a03 c;

    static {
        int i = lsb.c;
        int i2 = lsb.d;
        long j = lsb.e;
        String str = lsb.a;
        af3 af3Var = new af3();
        af3Var.c = new a03(i, j, str, i2);
        d = af3Var;
    }

    @Override // wz2
    public final void c(tz2 tz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // wz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
