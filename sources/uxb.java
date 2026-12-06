// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uxb implements byb {
    public boolean a;
    public final /* synthetic */ gw1 b;

    public uxb(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override // byb
    public final boolean b() {
        return this.a;
    }

    @Override // byb
    public final boolean h() {
        return true;
    }

    @Override // byb
    public final void j(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Da;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }
}
