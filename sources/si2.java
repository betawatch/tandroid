// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class si2 extends l26 implements ri2 {
    public final ui2 e;

    public si2(ui2 ui2Var) {
        this.e = ui2Var;
    }

    @Override // ri2
    public final boolean a(Throwable th) {
        return j().m(th);
    }

    @Override // ri2
    public final h26 getParent() {
        return j();
    }

    @Override // l26
    public final boolean k() {
        return true;
    }

    @Override // l26
    public final void l(Throwable th) {
        ((v26) this.e).i(j());
    }
}
