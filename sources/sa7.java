// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sa7 extends qc2 {
    public Runnable W;

    @Override // qc2, zd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        ra7 ra7Var = new ra7(this, (byte) 0);
        this.W = ra7Var;
        pl.e3(ra7Var);
    }

    @Override // qc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        if (e21.a) {
            ve4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // qc2, zd3, xc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
        }
        ra7 ra7Var = new ra7(this, (byte) 1);
        this.W = ra7Var;
        pl.e3(ra7Var);
    }

    @Override // zd3
    public final void F() {
    }
}
