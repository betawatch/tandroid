// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oyb implements vyb {
    public boolean a;
    public final /* synthetic */ kw1 b;

    public oyb(kw1 kw1Var, boolean z) {
        this.b = kw1Var;
        this.a = z;
    }

    @Override // vyb
    public final void C(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        iw1 iw1Var = this.b.Da;
        iw1Var.r(iw1Var.f, iw1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // vyb
    public final boolean b() {
        return this.a;
    }

    @Override // vyb
    public final boolean s() {
        return true;
    }
}
