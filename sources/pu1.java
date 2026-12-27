// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pu1 extends mea {
    public final /* synthetic */ rx1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(rx1 rx1Var, Context context, rx1 rx1Var2, int i, long j, krd krdVar) {
        super(context, rx1Var2, i, j, krdVar);
        this.M = rx1Var;
    }

    @Override // mea
    public final void b(boolean z) {
        rx1 rx1Var = this.M;
        rx1Var.M5();
        rx1Var.K5();
        wu1 wu1Var = rx1Var.fc;
        if (wu1Var != null) {
            wu1Var.setTranslationY(rx1Var.ca + getCurrentHeight());
        }
        if (z) {
            rx1Var.ma = true;
            rx1Var.hd();
        }
    }

    @Override // mea
    public final boolean f(jm9 jm9Var) {
        int i;
        rx1 rx1Var = this.M;
        rx1Var.J3 = jm9Var;
        rx1Var.K3 = jm9Var != null;
        if (jm9Var == null) {
            q57 mediaDataController = rx1Var.getMediaDataController();
            mediaDataController.c1.clear();
            mediaDataController.d1.clear();
            mediaDataController.e1.clear();
            rx1Var.Wb(false);
            rx1Var.Gd(0, 0, -1);
        }
        rx1Var.Jd();
        rx1Var.wd();
        rx1Var.M3 = rx1Var.o0.getSearchField().getText().toString();
        q57 mediaDataController2 = rx1Var.getMediaDataController();
        String str = rx1Var.M3;
        long j = rx1Var.q6;
        long j2 = rx1Var.i7;
        i = ((e) rx1Var).classGuid;
        mediaDataController2.b2(str, j, j2, i, 0, rx1Var.w4, false, rx1Var.H3, rx1Var.I3, (TextUtils.isEmpty(rx1Var.M3) && rx1Var.J3 == null) ? false : true, rx1Var.J3);
        an.x1(rx1Var.o0.getSearchField());
        return true;
    }

    @Override // mea
    public final void h(boolean z) {
        super.h(z);
        rx1 rx1Var = this.M;
        t7 t7Var = rx1Var.o0;
        g(t7Var != null && t7Var.w() && a() && rx1Var.N3 == null);
    }
}
