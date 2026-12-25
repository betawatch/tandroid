// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uu1 extends uda {
    public final /* synthetic */ wx1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu1(wx1 wx1Var, Context context, wx1 wx1Var2, int i, long j, z6c z6cVar) {
        super(context, wx1Var2, i, j, z6cVar);
        this.M = wx1Var;
    }

    @Override // uda
    public final void b(boolean z) {
        wx1 wx1Var = this.M;
        wx1Var.L5();
        wx1Var.J5();
        bv1 bv1Var = wx1Var.ec;
        if (bv1Var != null) {
            bv1Var.setTranslationY(wx1Var.ba + getCurrentHeight());
        }
        if (z) {
            wx1Var.la = true;
            wx1Var.ed();
        }
    }

    @Override // uda
    public final boolean f(pl9 pl9Var) {
        int i;
        wx1 wx1Var = this.M;
        wx1Var.J3 = pl9Var;
        wx1Var.K3 = pl9Var != null;
        if (pl9Var == null) {
            i57 mediaDataController = wx1Var.getMediaDataController();
            mediaDataController.c1.clear();
            mediaDataController.d1.clear();
            mediaDataController.e1.clear();
            wx1Var.Tb(false);
            wx1Var.Cd(0, 0, -1);
        }
        wx1Var.Fd();
        wx1Var.sd();
        wx1Var.M3 = wx1Var.o0.getSearchField().getText().toString();
        i57 mediaDataController2 = wx1Var.getMediaDataController();
        String str = wx1Var.M3;
        long j = wx1Var.p6;
        long j2 = wx1Var.h7;
        i = ((e) wx1Var).classGuid;
        mediaDataController2.b2(str, j, j2, i, 0, wx1Var.w4, false, wx1Var.H3, wx1Var.I3, (TextUtils.isEmpty(wx1Var.M3) && wx1Var.J3 == null) ? false : true, wx1Var.J3);
        cn.x1(wx1Var.o0.getSearchField());
        return true;
    }

    @Override // uda
    public final void h(boolean z) {
        super.h(z);
        wx1 wx1Var = this.M;
        t7 t7Var = wx1Var.o0;
        g(t7Var != null && t7Var.w() && a() && wx1Var.N3 == null);
    }
}
