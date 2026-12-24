// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m66 extends l86 {
    public static final /* synthetic */ long f = ez.a.objectFieldOffset(m66.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final c15 e;

    public m66(c15 c15Var) {
        this.e = c15Var;
    }

    @Override // l86
    public final boolean k() {
        return true;
    }

    @Override // l86
    public final void l(Throwable th) {
        if (ez.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
