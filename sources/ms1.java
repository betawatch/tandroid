// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ms1 extends j1a {
    public final /* synthetic */ ov1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(ov1 ov1Var, Context context, ov1 ov1Var2, int i, long j, ysb ysbVar) {
        super(context, ov1Var2, i, j, ysbVar);
        this.J = ov1Var;
    }

    @Override // j1a
    public final void b(boolean z) {
        ov1 ov1Var = this.J;
        ov1Var.E5();
        ov1Var.C5();
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            us1Var.setTranslationY(ov1Var.V9 + getCurrentHeight());
        }
        if (z) {
            ov1Var.ca = true;
            ov1Var.Pc();
        }
    }

    @Override // j1a
    public final boolean f(m99 m99Var) {
        int i;
        ov1 ov1Var = this.J;
        ov1Var.F3 = m99Var;
        ov1Var.G3 = m99Var != null;
        if (m99Var == null) {
            ov6 mediaDataController = ov1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            ov1Var.Ib(false);
            ov1Var.ld(0, 0, -1);
        }
        ov1Var.od();
        ov1Var.bd();
        ov1Var.I3 = ov1Var.k0.getSearchField().getText().toString();
        ov6 mediaDataController2 = ov1Var.getMediaDataController();
        String str = ov1Var.I3;
        long j = ov1Var.l6;
        long j2 = ov1Var.d7;
        i = ((e) ov1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, ov1Var.s4, false, ov1Var.D3, ov1Var.E3, (TextUtils.isEmpty(ov1Var.I3) && ov1Var.F3 == null) ? false : true, ov1Var.F3);
        gl.u1(ov1Var.k0.getSearchField());
        return true;
    }

    @Override // j1a
    public final void h(boolean z) {
        super.h(z);
        ov1 ov1Var = this.J;
        r7 r7Var = ov1Var.k0;
        g(r7Var != null && r7Var.w() && a() && ov1Var.J3 == null);
    }
}
