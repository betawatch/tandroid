// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class if3 extends k84 {
    public static final if3 d;
    public h03 c;

    static {
        int i = nwb.c;
        int i2 = nwb.d;
        long j = nwb.e;
        String str = nwb.a;
        if3 if3Var = new if3();
        if3Var.c = new h03(i, j, str, i2);
        d = if3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // d03
    public final void d(a03 a03Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // d03
    public final String toString() {
        return "Dispatchers.Default";
    }
}
