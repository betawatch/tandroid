// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fvb implements mvb {
    public boolean a;
    public final /* synthetic */ ov1 b;

    public fvb(ov1 ov1Var, boolean z) {
        this.b = ov1Var;
        this.a = z;
    }

    @Override // mvb
    public final boolean A() {
        return true;
    }

    @Override // mvb
    public final void K(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        mv1 mv1Var = this.b.Da;
        mv1Var.q(mv1Var.f, mv1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // mvb
    public final boolean b() {
        return this.a;
    }
}
