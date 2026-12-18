// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q8c implements x8c {
    public boolean a;
    public final /* synthetic */ zw1 b;

    public q8c(zw1 zw1Var, boolean z) {
        this.b = zw1Var;
        this.a = z;
    }

    @Override // x8c
    public final boolean a() {
        return this.a;
    }

    @Override // x8c
    public final boolean i() {
        return true;
    }

    @Override // x8c
    public final void m(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        xw1 xw1Var = this.b.Ka;
        xw1Var.r(xw1Var.f, xw1Var.g, z, Boolean.valueOf(z2), false);
    }
}
