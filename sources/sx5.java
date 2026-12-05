// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sx5 extends qz5 {
    public static final /* synthetic */ long f = rx.a.objectFieldOffset(sx5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final vu4 e;

    public sx5(vu4 vu4Var) {
        this.e = vu4Var;
    }

    @Override // qz5
    public final boolean k() {
        return true;
    }

    @Override // qz5
    public final void l(Throwable th) {
        if (rx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
