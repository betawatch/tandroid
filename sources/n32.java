// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n32 implements ud, u32, ny4 {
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

    @Override // ny4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= am.M(20.0f));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        this.a.d.dismiss();
    }
}
