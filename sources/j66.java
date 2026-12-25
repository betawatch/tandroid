// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j66 extends i86 {
    public static final /* synthetic */ long f = ez.a.objectFieldOffset(j66.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final a15 e;

    public j66(a15 a15Var) {
        this.e = a15Var;
    }

    @Override // i86
    public final boolean k() {
        return true;
    }

    @Override // i86
    public final void l(Throwable th) {
        if (ez.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
