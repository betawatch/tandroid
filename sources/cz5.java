// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cz5 extends z06 {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(cz5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final fv4 e;

    public cz5(fv4 fv4Var) {
        this.e = fv4Var;
    }

    @Override // z06
    public final boolean k() {
        return true;
    }

    @Override // z06
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
