// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l0c implements s0c {
    public boolean a;
    public final /* synthetic */ gw1 b;

    public l0c(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override // s0c
    public final void N(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Ga;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // s0c
    public final boolean a() {
        return this.a;
    }

    @Override // s0c
    public final boolean p() {
        return true;
    }
}
