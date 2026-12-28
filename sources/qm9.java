// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qm9 extends l26 {
    public final lc1 e;

    public qm9(lc1 lc1Var) {
        this.e = lc1Var;
    }

    @Override // l26
    public final boolean k() {
        return false;
    }

    @Override // l26
    public final void l(Throwable th) {
        this.e.resumeWith(j4f.a);
    }
}
