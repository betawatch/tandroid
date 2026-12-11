// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kyb implements ryb {
    public boolean a;
    public final /* synthetic */ hw1 b;

    public kyb(hw1 hw1Var, boolean z) {
        this.b = hw1Var;
        this.a = z;
    }

    @Override // ryb
    public final boolean b() {
        return this.a;
    }

    @Override // ryb
    public final boolean t() {
        return true;
    }

    @Override // ryb
    public final void y(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        fw1 fw1Var = this.b.Ha;
        fw1Var.r(fw1Var.f, fw1Var.g, z, Boolean.valueOf(z2), false);
    }
}
