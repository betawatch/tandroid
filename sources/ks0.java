// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ks0 extends os0 {
    public final /* synthetic */ ps0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(ps0 ps0Var, Context context) {
        super(ps0Var, context);
        this.w = ps0Var;
    }

    @Override // os0, df9
    public final void f() {
        super.f();
        ps0 ps0Var = this.w;
        if (ps0Var.r.getVisibility() == 0) {
            ps0Var.x.f();
        }
        gbb gbbVar = ps0Var.E;
        if (gbbVar != null) {
            zdb zdbVar = this.e;
            gbbVar.e(zdbVar != null && zdbVar.C, true);
        }
    }
}
