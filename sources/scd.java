// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class scd extends rcd {
    public scd() {
    }

    @Override // ucd
    public void c(int i, sw5 sw5Var) {
        this.c.setInsets(cdd.a(i), sw5Var.d());
    }

    @Override // ucd
    public void d(int i, sw5 sw5Var) {
        this.c.setInsetsIgnoringVisibility(cdd.a(i), sw5Var.d());
    }

    @Override // ucd
    public void j(int i, boolean z) {
        this.c.setVisible(cdd.a(i), z);
    }

    public scd(edd eddVar) {
        super(eddVar);
    }
}
