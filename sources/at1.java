// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class at1 extends k7a {
    public final /* synthetic */ zv1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(zv1 zv1Var, Context context, zv1 zv1Var2, int i, long j, k0c k0cVar) {
        super(context, zv1Var2, i, j, k0cVar);
        this.J = zv1Var;
    }

    @Override // k7a
    public final void b(boolean z) {
        zv1 zv1Var = this.J;
        zv1Var.E5();
        zv1Var.C5();
        gt1 gt1Var = zv1Var.bc;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.X9 + getCurrentHeight());
        }
        if (z) {
            zv1Var.ha = true;
            zv1Var.Uc();
        }
    }

    @Override // k7a
    public final boolean f(vf9 vf9Var) {
        int i;
        zv1 zv1Var = this.J;
        zv1Var.G3 = vf9Var;
        zv1Var.H3 = vf9Var != null;
        if (vf9Var == null) {
            uz6 mediaDataController = zv1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            zv1Var.Kb(false);
            zv1Var.sd(0, 0, -1);
        }
        zv1Var.vd();
        zv1Var.id();
        zv1Var.J3 = zv1Var.l0.getSearchField().getText().toString();
        uz6 mediaDataController2 = zv1Var.getMediaDataController();
        String str = zv1Var.J3;
        long j = zv1Var.m6;
        long j2 = zv1Var.e7;
        i = ((e) zv1Var).classGuid;
        mediaDataController2.b2(str, j, j2, i, 0, zv1Var.t4, false, zv1Var.E3, zv1Var.F3, (TextUtils.isEmpty(zv1Var.J3) && zv1Var.G3 == null) ? false : true, zv1Var.G3);
        bm.x1(zv1Var.l0.getSearchField());
        return true;
    }

    @Override // k7a
    public final void h(boolean z) {
        super.h(z);
        zv1 zv1Var = this.J;
        t7 t7Var = zv1Var.l0;
        g(t7Var != null && t7Var.w() && a() && zv1Var.K3 == null);
    }
}
