// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sac implements zac {
    public boolean a;
    public final /* synthetic */ yx1 b;

    public sac(yx1 yx1Var, boolean z) {
        this.b = yx1Var;
        this.a = z;
    }

    @Override // zac
    public final boolean a() {
        return this.a;
    }

    @Override // zac
    public final boolean o() {
        return true;
    }

    @Override // zac
    public final void u(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        wx1 wx1Var = this.b.Ma;
        wx1Var.s(wx1Var.f, wx1Var.g, z, Boolean.valueOf(z2), false);
    }
}
