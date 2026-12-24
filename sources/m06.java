// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class m06 extends j26 {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(m06.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final aw4 e;

    public m06(aw4 aw4Var) {
        this.e = aw4Var;
    }

    @Override // j26
    public final boolean k() {
        return true;
    }

    @Override // j26
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
