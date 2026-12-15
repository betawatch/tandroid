// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cdd extends bdd {
    public cdd() {
    }

    @Override // bdd, ddd
    public void c(int i, uw5 uw5Var) {
        this.c.setInsets(mdd.a(i), uw5Var.d());
    }

    @Override // bdd, ddd
    public void d(int i, uw5 uw5Var) {
        this.c.setInsetsIgnoringVisibility(mdd.a(i), uw5Var.d());
    }

    @Override // bdd, ddd
    public void j(int i, boolean z) {
        this.c.setVisible(mdd.a(i), z);
    }

    public cdd(ndd nddVar) {
        super(nddVar);
    }
}
