// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ht1 extends d4a {
    public final /* synthetic */ hw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht1(hw1 hw1Var, Context context, hw1 hw1Var2, int i, long j, ewb ewbVar) {
        super(context, hw1Var2, i, j, ewbVar);
        this.J = hw1Var;
    }

    @Override // d4a
    public final void b(boolean z) {
        hw1 hw1Var = this.J;
        hw1Var.G5();
        hw1Var.E5();
        nt1 nt1Var = hw1Var.Zb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(hw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            hw1Var.ga = true;
            hw1Var.Tc();
        }
    }

    @Override // d4a
    public final boolean f(sc9 sc9Var) {
        int i;
        hw1 hw1Var = this.J;
        hw1Var.F3 = sc9Var;
        hw1Var.G3 = sc9Var != null;
        if (sc9Var == null) {
            rx6 mediaDataController = hw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            hw1Var.Lb(false);
            hw1Var.qd(0, 0, -1);
        }
        hw1Var.td();
        hw1Var.gd();
        hw1Var.I3 = hw1Var.k0.getSearchField().getText().toString();
        rx6 mediaDataController2 = hw1Var.getMediaDataController();
        String str = hw1Var.I3;
        long j = hw1Var.l6;
        long j2 = hw1Var.d7;
        i = ((e) hw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, hw1Var.s4, false, hw1Var.D3, hw1Var.E3, (TextUtils.isEmpty(hw1Var.I3) && hw1Var.F3 == null) ? false : true, hw1Var.F3);
        am.w1(hw1Var.k0.getSearchField());
        return true;
    }

    @Override // d4a
    public final void h(boolean z) {
        super.h(z);
        hw1 hw1Var = this.J;
        t7 t7Var = hw1Var.k0;
        g(t7Var != null && t7Var.w() && a() && hw1Var.J3 == null);
    }
}
