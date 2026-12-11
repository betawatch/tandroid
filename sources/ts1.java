// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ts1 extends rf2 {
    public final /* synthetic */ hw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(hw1 hw1Var, Context context) {
        super(context);
        this.f = hw1Var;
    }

    @Override // rf2
    public final void a(boolean z) {
        hw1 hw1Var = this.f;
        hw1Var.G5();
        hw1Var.E5();
        hw1Var.H5();
        hw1Var.I5();
        nt1 nt1Var = hw1Var.Zb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(hw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            hw1Var.O7();
        } else {
            hw1Var.ga = true;
            hw1Var.Tc();
        }
    }
}
