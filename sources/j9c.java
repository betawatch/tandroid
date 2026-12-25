// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j9c implements q9c {
    public boolean a;
    public final /* synthetic */ wx1 b;

    public j9c(wx1 wx1Var, boolean z) {
        this.b = wx1Var;
        this.a = z;
    }

    @Override // q9c
    public final boolean a() {
        return this.a;
    }

    @Override // q9c
    public final boolean o() {
        return true;
    }

    @Override // q9c
    public final void u(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ux1 ux1Var = this.b.Ma;
        ux1Var.s(ux1Var.f, ux1Var.g, z, Boolean.valueOf(z2), false);
    }
}
