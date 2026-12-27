// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c66 extends b86 {
    public static final /* synthetic */ long f = cz.a.objectFieldOffset(c66.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final v05 e;

    public c66(v05 v05Var) {
        this.e = v05Var;
    }

    @Override // b86
    public final boolean k() {
        return true;
    }

    @Override // b86
    public final void l(Throwable th) {
        if (cz.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
