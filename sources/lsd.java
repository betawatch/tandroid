// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lsd implements ssd {
    public boolean a;
    public final /* synthetic */ qx1 b;

    public lsd(qx1 qx1Var, boolean z) {
        this.b = qx1Var;
        this.a = z;
    }

    @Override // ssd
    public final void M0(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ox1 ox1Var = this.b.Na;
        ox1Var.s(ox1Var.f, ox1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // ssd
    public final boolean a() {
        return this.a;
    }

    @Override // ssd
    public final boolean c0() {
        return true;
    }
}
