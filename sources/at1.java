// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class at1 extends a2a {
    public final /* synthetic */ cw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(cw1 cw1Var, Context context, cw1 cw1Var2, int i, long j, stb stbVar) {
        super(context, cw1Var2, i, j, stbVar);
        this.J = cw1Var;
    }

    @Override // a2a
    public final void b(boolean z) {
        cw1 cw1Var = this.J;
        cw1Var.F5();
        cw1Var.D5();
        it1 it1Var = cw1Var.Qb;
        if (it1Var != null) {
            it1Var.setTranslationY(cw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            cw1Var.ca = true;
            cw1Var.Qc();
        }
    }

    @Override // a2a
    public final boolean f(ga9 ga9Var) {
        int i;
        cw1 cw1Var = this.J;
        cw1Var.F3 = ga9Var;
        cw1Var.G3 = ga9Var != null;
        if (ga9Var == null) {
            iw6 mediaDataController = cw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            cw1Var.Jb(false);
            cw1Var.nd(0, 0, -1);
        }
        cw1Var.qd();
        cw1Var.dd();
        cw1Var.I3 = cw1Var.k0.getSearchField().getText().toString();
        iw6 mediaDataController2 = cw1Var.getMediaDataController();
        String str = cw1Var.I3;
        long j = cw1Var.l6;
        long j2 = cw1Var.d7;
        i = ((e) cw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, cw1Var.s4, false, cw1Var.D3, cw1Var.E3, (TextUtils.isEmpty(cw1Var.I3) && cw1Var.F3 == null) ? false : true, cw1Var.F3);
        pl.v1(cw1Var.k0.getSearchField());
        return true;
    }

    @Override // a2a
    public final void h(boolean z) {
        super.h(z);
        cw1 cw1Var = this.J;
        r7 r7Var = cw1Var.k0;
        g(r7Var != null && r7Var.w() && a() && cw1Var.J3 == null);
    }
}
