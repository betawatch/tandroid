// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pw5 extends ly5 {
    public static final /* synthetic */ long f = dx.a.objectFieldOffset(pw5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final tt4 e;

    public pw5(tt4 tt4Var) {
        this.e = tt4Var;
    }

    @Override // ly5
    public final boolean k() {
        return true;
    }

    @Override // ly5
    public final void l(Throwable th) {
        if (dx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
