// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
