// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qsb implements xsb {
    public boolean a;
    public final /* synthetic */ cv1 b;

    public qsb(cv1 cv1Var, boolean z) {
        this.b = cv1Var;
        this.a = z;
    }

    @Override // xsb
    public final boolean a() {
        return this.a;
    }

    @Override // xsb
    public final boolean s() {
        return true;
    }

    @Override // xsb
    public final void w(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        av1 av1Var = this.b.Ca;
        av1Var.q(av1Var.f, av1Var.g, z, Boolean.valueOf(z2), false);
    }
}
