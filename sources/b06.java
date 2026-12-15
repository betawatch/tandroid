// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b06 extends y16 {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(b06.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final vv4 e;

    public b06(vv4 vv4Var) {
        this.e = vv4Var;
    }

    @Override // y16
    public final boolean k() {
        return true;
    }

    @Override // y16
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
