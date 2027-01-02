// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oc3 extends c54 {
    public static final oc3 d;
    public bx2 c;

    static {
        int i = ere.c;
        int i2 = ere.d;
        long j = ere.e;
        String str = ere.a;
        oc3 oc3Var = new oc3();
        oc3Var.c = new bx2(i, j, str, i2);
        d = oc3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // xw2
    public final void d(uw2 uw2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // xw2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
