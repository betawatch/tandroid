// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dvb implements kvb {
    public boolean a;
    public final /* synthetic */ ov1 b;

    public dvb(ov1 ov1Var, boolean z) {
        this.b = ov1Var;
        this.a = z;
    }

    @Override // kvb
    public final boolean A() {
        return true;
    }

    @Override // kvb
    public final void K(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        mv1 mv1Var = this.b.Da;
        mv1Var.q(mv1Var.f, mv1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // kvb
    public final boolean b() {
        return this.a;
    }
}
