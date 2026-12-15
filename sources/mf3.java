// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mf3 extends k84 {
    public static final mf3 d;
    public k03 c;

    static {
        int i = ttb.c;
        int i2 = ttb.d;
        long j = ttb.e;
        String str = ttb.a;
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
