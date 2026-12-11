// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx0 implements u32, ny4, ud {
    public final /* synthetic */ fy0 a;

    public /* synthetic */ fx0(fy0 fy0Var) {
        this.a = fy0Var;
    }

    @Override // u32
    public final void e(boolean z) {
        fy0 fy0Var = this.a;
        if (fy0Var.f0 && z) {
            return;
        }
        fy0Var.m(true);
    }

    @Override // ny4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= am.M(20.0f));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        this.a.m(false);
    }
}
