// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class az5 extends x06 {
    public static final /* synthetic */ long f = ay.a.objectFieldOffset(az5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final dv4 e;

    public az5(dv4 dv4Var) {
        this.e = dv4Var;
    }

    @Override // x06
    public final boolean k() {
        return true;
    }

    @Override // x06
    public final void l(Throwable th) {
        if (ay.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
