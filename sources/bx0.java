// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
