// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bx0 implements n32, kz4, vd {
    public final /* synthetic */ by0 a;

    public /* synthetic */ bx0(by0 by0Var) {
        this.a = by0Var;
    }

    @Override // kz4
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // n32
    public final void l(boolean z) {
        by0 by0Var = this.a;
        if (by0Var.f0 && z) {
            return;
        }
        by0Var.m(true);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        this.a.m(false);
    }
}
