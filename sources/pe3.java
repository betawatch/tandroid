// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pe3 extends p74 {
    public static final pe3 d;
    public qz2 c;

    static {
        int i = wpb.c;
        int i2 = wpb.d;
        long j = wpb.e;
        String str = wpb.a;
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
