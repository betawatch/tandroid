// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ht1 extends l5a {
    public final /* synthetic */ gw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht1(gw1 gw1Var, Context context, gw1 gw1Var2, int i, long j, yxb yxbVar) {
        super(context, gw1Var2, i, j, yxbVar);
        this.J = gw1Var;
    }

    @Override // l5a
    public final void b(boolean z) {
        gw1 gw1Var = this.J;
        gw1Var.E5();
        gw1Var.C5();
        nt1 nt1Var = gw1Var.Yb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            gw1Var.fa = true;
            gw1Var.Qc();
        }
    }

    @Override // l5a
    public final boolean f(xd9 xd9Var) {
        int i;
        gw1 gw1Var = this.J;
        gw1Var.F3 = xd9Var;
        gw1Var.G3 = xd9Var != null;
        if (xd9Var == null) {
            py6 mediaDataController = gw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            gw1Var.Hb(false);
            gw1Var.od(0, 0, -1);
        }
        gw1Var.rd();
        gw1Var.ed();
        gw1Var.I3 = gw1Var.k0.getSearchField().getText().toString();
        py6 mediaDataController2 = gw1Var.getMediaDataController();
        String str = gw1Var.I3;
        long j = gw1Var.l6;
        long j2 = gw1Var.d7;
        i = ((e) gw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, gw1Var.s4, false, gw1Var.D3, gw1Var.E3, (TextUtils.isEmpty(gw1Var.I3) && gw1Var.F3 == null) ? false : true, gw1Var.F3);
        bm.w1(gw1Var.k0.getSearchField());
        return true;
    }

    @Override // l5a
    public final void h(boolean z) {
        super.h(z);
        gw1 gw1Var = this.J;
        t7 t7Var = gw1Var.k0;
        g(t7Var != null && t7Var.w() && a() && gw1Var.J3 == null);
    }
}
