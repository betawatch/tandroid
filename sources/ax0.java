// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ax0 implements u32, ly4, td {
    public final /* synthetic */ ay0 a;

    public /* synthetic */ ax0(ay0 ay0Var) {
        this.a = ay0Var;
    }

    @Override // u32
    public final void e(boolean z) {
        ay0 ay0Var = this.a;
        if (ay0Var.f0 && z) {
            return;
        }
        ay0Var.m(true);
    }

    @Override // ly4
    public final Object l(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= ul.M(20.0f));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.a.m(false);
    }
}
