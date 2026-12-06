// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n32 implements td, u32, ly4 {
    public final /* synthetic */ w32 a;

    public /* synthetic */ n32(w32 w32Var) {
        this.a = w32Var;
    }

    @Override // u32
    public final void e(boolean z) {
        w32 w32Var = this.a;
        if (w32Var.c0()) {
            return;
        }
        w32Var.U.d(0.0f);
    }

    @Override // ly4
    public final Object l(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= ul.M(20.0f));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.a.d.dismiss();
    }
}
