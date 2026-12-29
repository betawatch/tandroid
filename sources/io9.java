// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class io9 extends m26 {
    public final n26 e;

    public io9(n26 n26Var) {
        this.e = n26Var;
    }

    @Override // m26
    public final boolean k() {
        return false;
    }

    @Override // m26
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof vr2;
        n26 n26Var = this.e;
        if (z) {
            n26Var.resumeWith(wzh.a(((vr2) v).a));
        } else {
            n26Var.resumeWith(ogg.a(v));
        }
    }
}
