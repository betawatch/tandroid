// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bs1 extends g0a {
    public final /* synthetic */ cv1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs1(cv1 cv1Var, Context context, cv1 cv1Var2, int i, long j, trb trbVar) {
        super(context, cv1Var2, i, j, trbVar);
        this.J = cv1Var;
    }

    @Override // g0a
    public final void b(boolean z) {
        cv1 cv1Var = this.J;
        cv1Var.E5();
        cv1Var.C5();
        is1 is1Var = cv1Var.Qb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.V9 + getCurrentHeight());
        }
        if (z) {
            cv1Var.ca = true;
            cv1Var.Qc();
        }
    }

    @Override // g0a
    public final boolean f(k89 k89Var) {
        int i;
        cv1 cv1Var = this.J;
        cv1Var.F3 = k89Var;
        cv1Var.G3 = k89Var != null;
        if (k89Var == null) {
            qu6 mediaDataController = cv1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            cv1Var.Ib(false);
            cv1Var.md(0, 0, -1);
        }
        cv1Var.pd();
        cv1Var.cd();
        cv1Var.I3 = cv1Var.k0.getSearchField().getText().toString();
        qu6 mediaDataController2 = cv1Var.getMediaDataController();
        String str = cv1Var.I3;
        long j = cv1Var.l6;
        long j2 = cv1Var.d7;
        i = ((e) cv1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, cv1Var.s4, false, cv1Var.D3, cv1Var.E3, (TextUtils.isEmpty(cv1Var.I3) && cv1Var.F3 == null) ? false : true, cv1Var.F3);
        hl.u1(cv1Var.k0.getSearchField());
        return true;
    }

    @Override // g0a
    public final void h(boolean z) {
        super.h(z);
        cv1 cv1Var = this.J;
        r7 r7Var = cv1Var.k0;
        g(r7Var != null && r7Var.w() && a() && cv1Var.J3 == null);
    }
}
