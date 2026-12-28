// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pm9 extends l26 {
    public final m26 e;

    public pm9(m26 m26Var) {
        this.e = m26Var;
    }

    @Override // l26
    public final boolean k() {
        return false;
    }

    @Override // l26
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ur2;
        m26 m26Var = this.e;
        if (z) {
            m26Var.resumeWith(gwh.a(((ur2) v).a));
        } else {
            m26Var.resumeWith(ycg.a(v));
        }
    }
}
