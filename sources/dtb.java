// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dtb implements ktb {
    public boolean a;
    public final /* synthetic */ zv1 b;

    public dtb(zv1 zv1Var, boolean z) {
        this.b = zv1Var;
        this.a = z;
    }

    @Override // ktb
    public final boolean a() {
        return this.a;
    }

    @Override // ktb
    public final boolean s() {
        return true;
    }

    @Override // ktb
    public final void w(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        xv1 xv1Var = this.b.Ca;
        xv1Var.q(xv1Var.f, xv1Var.g, z, Boolean.valueOf(z2), false);
    }
}
