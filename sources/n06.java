// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n06 extends m26 {
    public static final /* synthetic */ long f = ny.a.objectFieldOffset(n06.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final xw4 e;

    public n06(xw4 xw4Var) {
        this.e = xw4Var;
    }

    @Override // m26
    public final boolean k() {
        return true;
    }

    @Override // m26
    public final void l(Throwable th) {
        if (ny.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
