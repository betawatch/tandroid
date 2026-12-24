// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g32 implements vd, n32, kz4 {
    public final /* synthetic */ p32 a;

    public /* synthetic */ g32(p32 p32Var) {
        this.a = p32Var;
    }

    @Override // kz4
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // n32
    public final void l(boolean z) {
        p32 p32Var = this.a;
        if (p32Var.c0()) {
            return;
        }
        p32Var.U.d(0.0f);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        this.a.d.dismiss();
    }
}
