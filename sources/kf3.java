// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kf3 extends v84 {
    public static final kf3 d;
    public qz2 c;

    static {
        int i = xhe.c;
        int i2 = xhe.d;
        long j = xhe.e;
        String str = xhe.a;
        kf3 kf3Var = new kf3();
        kf3Var.c = new qz2(i, j, str, i2);
        d = kf3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // mz2
    public final void d(jz2 jz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // mz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
