// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tcd extends scd {
    public tcd() {
    }

    @Override // scd, ucd
    public void c(int i, sw5 sw5Var) {
        this.c.setInsets(ddd.a(i), sw5Var.d());
    }

    @Override // scd, ucd
    public void d(int i, sw5 sw5Var) {
        this.c.setInsetsIgnoringVisibility(ddd.a(i), sw5Var.d());
    }

    @Override // scd, ucd
    public void j(int i, boolean z) {
        this.c.setVisible(ddd.a(i), z);
    }

    public tcd(edd eddVar) {
        super(eddVar);
    }
}
