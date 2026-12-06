// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ft1 extends r3a {
    public final /* synthetic */ gw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft1(gw1 gw1Var, Context context, gw1 gw1Var2, int i, long j, nvb nvbVar) {
        super(context, gw1Var2, i, j, nvbVar);
        this.J = gw1Var;
    }

    @Override // r3a
    public final void b(boolean z) {
        gw1 gw1Var = this.J;
        gw1Var.F5();
        gw1Var.D5();
        mt1 mt1Var = gw1Var.Vb;
        if (mt1Var != null) {
            mt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            gw1Var.ca = true;
            gw1Var.Sc();
        }
    }

    @Override // r3a
    public final boolean f(wb9 wb9Var) {
        int i;
        gw1 gw1Var = this.J;
        gw1Var.F3 = wb9Var;
        gw1Var.G3 = wb9Var != null;
        if (wb9Var == null) {
            yw6 mediaDataController = gw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            gw1Var.Kb(false);
            gw1Var.pd(0, 0, -1);
        }
        gw1Var.sd();
        gw1Var.fd();
        gw1Var.I3 = gw1Var.k0.getSearchField().getText().toString();
        yw6 mediaDataController2 = gw1Var.getMediaDataController();
        String str = gw1Var.I3;
        long j = gw1Var.l6;
        long j2 = gw1Var.d7;
        i = ((e) gw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, gw1Var.s4, false, gw1Var.D3, gw1Var.E3, (TextUtils.isEmpty(gw1Var.I3) && gw1Var.F3 == null) ? false : true, gw1Var.F3);
        ul.v1(gw1Var.k0.getSearchField());
        return true;
    }

    @Override // r3a
    public final void h(boolean z) {
        super.h(z);
        gw1 gw1Var = this.J;
        t7 t7Var = gw1Var.k0;
        g(t7Var != null && t7Var.w() && a() && gw1Var.J3 == null);
    }
}
