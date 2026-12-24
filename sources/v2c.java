// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v2c implements c3c {
    public boolean a;
    public final /* synthetic */ zv1 b;

    public v2c(zv1 zv1Var, boolean z) {
        this.b = zv1Var;
        this.a = z;
    }

    @Override // c3c
    public final boolean a() {
        return this.a;
    }

    @Override // c3c
    public final boolean i() {
        return true;
    }

    @Override // c3c
    public final void n(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        xv1 xv1Var = this.b.Ia;
        xv1Var.q(xv1Var.f, xv1Var.g, z, Boolean.valueOf(z2), false);
    }
}
