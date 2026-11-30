// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cd3 extends z54 {
    public static final cd3 d;
    public ey2 c;

    static {
        int i = wnb.c;
        int i2 = wnb.d;
        long j = wnb.e;
        String str = wnb.a;
        cd3 cd3Var = new cd3();
        cd3Var.c = new ey2(i, j, str, i2);
        d = cd3Var;
    }

    @Override // ay2
    public final void c(xx2 xx2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ay2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
