// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ci3 extends ic4 {
    public static final ci3 d;
    public i23 c;

    static {
        int i = emd.c;
        int i2 = emd.d;
        long j = emd.e;
        String str = emd.a;
        ci3 ci3Var = new ci3();
        ci3Var.c = new i23(i, j, str, i2);
        d = ci3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // e23
    public final void d(b23 b23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // e23
    public final String toString() {
        return "Dispatchers.Default";
    }
}
