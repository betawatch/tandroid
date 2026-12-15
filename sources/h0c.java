// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h0c implements o0c {
    public boolean a;
    public final /* synthetic */ gw1 b;

    public h0c(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override // o0c
    public final void N(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Ga;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // o0c
    public final boolean a() {
        return this.a;
    }

    @Override // o0c
    public final boolean p() {
        return true;
    }
}
