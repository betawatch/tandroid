// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kt1 extends m4a {
    public final /* synthetic */ kw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt1(kw1 kw1Var, Context context, kw1 kw1Var2, int i, long j, iwb iwbVar) {
        super(context, kw1Var2, i, j, iwbVar);
        this.J = kw1Var;
    }

    @Override // m4a
    public final void b(boolean z) {
        kw1 kw1Var = this.J;
        kw1Var.F5();
        kw1Var.D5();
        qt1 qt1Var = kw1Var.Vb;
        if (qt1Var != null) {
            qt1Var.setTranslationY(kw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            kw1Var.ca = true;
            kw1Var.Sc();
        }
    }

    @Override // m4a
    public final boolean f(bd9 bd9Var) {
        int i;
        kw1 kw1Var = this.J;
        kw1Var.F3 = bd9Var;
        kw1Var.G3 = bd9Var != null;
        if (bd9Var == null) {
            dy6 mediaDataController = kw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            kw1Var.Kb(false);
            kw1Var.pd(0, 0, -1);
        }
        kw1Var.sd();
        kw1Var.fd();
        kw1Var.I3 = kw1Var.k0.getSearchField().getText().toString();
        dy6 mediaDataController2 = kw1Var.getMediaDataController();
        String str = kw1Var.I3;
        long j = kw1Var.l6;
        long j2 = kw1Var.d7;
        i = ((e) kw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, kw1Var.s4, false, kw1Var.D3, kw1Var.E3, (TextUtils.isEmpty(kw1Var.I3) && kw1Var.F3 == null) ? false : true, kw1Var.F3);
        bm.w1(kw1Var.k0.getSearchField());
        return true;
    }

    @Override // m4a
    public final void h(boolean z) {
        super.h(z);
        kw1 kw1Var = this.J;
        t7 t7Var = kw1Var.k0;
        g(t7Var != null && t7Var.w() && a() && kw1Var.J3 == null);
    }
}
