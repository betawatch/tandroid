// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e66 extends d86 {
    public static final /* synthetic */ long f = cz.a.objectFieldOffset(e66.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final w05 e;

    public e66(w05 w05Var) {
        this.e = w05Var;
    }

    @Override // d86
    public final boolean k() {
        return true;
    }

    @Override // d86
    public final void l(Throwable th) {
        if (cz.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
