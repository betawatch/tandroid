// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nxb implements uxb {
    public boolean a;
    public final /* synthetic */ bw1 b;

    public nxb(bw1 bw1Var, boolean z) {
        this.b = bw1Var;
        this.a = z;
    }

    @Override // uxb
    public final void K(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        zv1 zv1Var = this.b.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // uxb
    public final boolean b() {
        return this.a;
    }

    @Override // uxb
    public final boolean z() {
        return true;
    }
}
