// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mi3 extends qc4 {
    public static final mi3 d;
    public r23 c;

    static {
        int i = i4c.c;
        int i2 = i4c.d;
        long j = i4c.e;
        String str = i4c.a;
        mi3 mi3Var = new mi3();
        mi3Var.c = new r23(i, j, str, i2);
        d = mi3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // n23
    public final void d(k23 k23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // n23
    public final String toString() {
        return "Dispatchers.Default";
    }
}
