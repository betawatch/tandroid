// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qe3 extends q74 {
    public static final qe3 d;
    public rz2 c;

    static {
        int i = wpb.c;
        int i2 = wpb.d;
        long j = wpb.e;
        String str = wpb.a;
        qe3 qe3Var = new qe3();
        qe3Var.c = new rz2(i, j, str, i2);
        d = qe3Var;
    }

    @Override // nz2
    public final void c(kz2 kz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // nz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
