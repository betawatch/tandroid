// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ms1 extends k1a {
    public final /* synthetic */ ov1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(ov1 ov1Var, Context context, ov1 ov1Var2, int i, long j, atb atbVar) {
        super(context, ov1Var2, i, j, atbVar);
        this.J = ov1Var;
    }

    @Override // k1a
    public final void b(boolean z) {
        ov1 ov1Var = this.J;
        ov1Var.F5();
        ov1Var.D5();
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            us1Var.setTranslationY(ov1Var.V9 + getCurrentHeight());
        }
        if (z) {
            ov1Var.ca = true;
            ov1Var.Qc();
        }
    }

    @Override // k1a
    public final boolean f(o99 o99Var) {
        int i;
        ov1 ov1Var = this.J;
        ov1Var.F3 = o99Var;
        ov1Var.G3 = o99Var != null;
        if (o99Var == null) {
            nv6 mediaDataController = ov1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            ov1Var.Jb(false);
            ov1Var.md(0, 0, -1);
        }
        ov1Var.pd();
        ov1Var.cd();
        ov1Var.I3 = ov1Var.k0.getSearchField().getText().toString();
        nv6 mediaDataController2 = ov1Var.getMediaDataController();
        String str = ov1Var.I3;
        long j = ov1Var.l6;
        long j2 = ov1Var.d7;
        i = ((e) ov1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, ov1Var.s4, false, ov1Var.D3, ov1Var.E3, (TextUtils.isEmpty(ov1Var.I3) && ov1Var.F3 == null) ? false : true, ov1Var.F3);
        gl.u1(ov1Var.k0.getSearchField());
        return true;
    }

    @Override // k1a
    public final void h(boolean z) {
        super.h(z);
        ov1 ov1Var = this.J;
        r7 r7Var = ov1Var.k0;
        g(r7Var != null && r7Var.w() && a() && ov1Var.J3 == null);
    }
}
