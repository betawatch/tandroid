// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pe3 extends p74 {
    public static final pe3 d;
    public qz2 c;

    static {
        int i = jrb.c;
        int i2 = jrb.d;
        long j = jrb.e;
        String str = jrb.a;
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
