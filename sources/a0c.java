// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a0c implements h0c {
    public boolean a;
    public final /* synthetic */ gw1 b;

    public a0c(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override // h0c
    public final void N(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Ga;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // h0c
    public final boolean a() {
        return this.a;
    }

    @Override // h0c
    public final boolean p() {
        return true;
    }
}
