// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ou1 extends nda {
    public final /* synthetic */ qx1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou1(qx1 qx1Var, Context context, qx1 qx1Var2, int i, long j, bqd bqdVar) {
        super(context, qx1Var2, i, j, bqdVar);
        this.M = qx1Var;
    }

    @Override // nda
    public final void b(boolean z) {
        qx1 qx1Var = this.M;
        qx1Var.M5();
        qx1Var.K5();
        vu1 vu1Var = qx1Var.fc;
        if (vu1Var != null) {
            vu1Var.setTranslationY(qx1Var.ca + getCurrentHeight());
        }
        if (z) {
            qx1Var.ma = true;
            qx1Var.hd();
        }
    }

    @Override // nda
    public final boolean f(kl9 kl9Var) {
        int i;
        qx1 qx1Var = this.M;
        qx1Var.J3 = kl9Var;
        qx1Var.K3 = kl9Var != null;
        if (kl9Var == null) {
            c57 mediaDataController = qx1Var.getMediaDataController();
            mediaDataController.c1.clear();
            mediaDataController.d1.clear();
            mediaDataController.e1.clear();
            qx1Var.Wb(false);
            qx1Var.Gd(0, 0, -1);
        }
        qx1Var.Jd();
        qx1Var.wd();
        qx1Var.M3 = qx1Var.o0.getSearchField().getText().toString();
        c57 mediaDataController2 = qx1Var.getMediaDataController();
        String str = qx1Var.M3;
        long j = qx1Var.q6;
        long j2 = qx1Var.i7;
        i = ((e) qx1Var).classGuid;
        mediaDataController2.b2(str, j, j2, i, 0, qx1Var.w4, false, qx1Var.H3, qx1Var.I3, (TextUtils.isEmpty(qx1Var.M3) && qx1Var.J3 == null) ? false : true, qx1Var.J3);
        an.x1(qx1Var.o0.getSearchField());
        return true;
    }

    @Override // nda
    public final void h(boolean z) {
        super.h(z);
        qx1 qx1Var = this.M;
        t7 t7Var = qx1Var.o0;
        g(t7Var != null && t7Var.w() && a() && qx1Var.N3 == null);
    }
}
