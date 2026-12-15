// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j0c implements q0c {
    public boolean a;
    public final /* synthetic */ gw1 b;

    public j0c(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override // q0c
    public final void N(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Ga;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // q0c
    public final boolean a() {
        return this.a;
    }

    @Override // q0c
    public final boolean p() {
        return true;
    }
}
