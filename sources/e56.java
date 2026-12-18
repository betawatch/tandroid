// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e56 extends d76 {
    public static final /* synthetic */ long f = ey.a.objectFieldOffset(e56.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final xz4 e;

    public e56(xz4 xz4Var) {
        this.e = xz4Var;
    }

    @Override // d76
    public final boolean k() {
        return true;
    }

    @Override // d76
    public final void l(Throwable th) {
        if (ey.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
