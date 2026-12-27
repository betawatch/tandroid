// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lt1 implements ng2 {
    public final /* synthetic */ qx1 a;

    public lt1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // ng2
    public final void dismiss() {
        this.a.n0.U(null, null);
    }

    @Override // ng2
    public final void p() {
        qx1 qx1Var = this.a;
        qx1Var.Xc(true);
        w51.A(qx1Var, qx1Var.getMessagesController().t2(qx1Var.q6, qx1Var.c(), null), qx1Var.Na).j();
    }

    @Override // ng2
    public final void r() {
        qx1 qx1Var = this.a;
        if (qx1Var.q6 == 0 || qx1Var.k4 == 3) {
            return;
        }
        if (qx1Var.f != null) {
            qx1Var.getMessagesController().p4(qx1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", qx1Var.q6);
        if (qx1Var.c() != 0) {
            bundle.putLong("topic_id", qx1Var.c());
        }
        qx1Var.presentFragment(new ob9(bundle, qx1Var.Na));
    }

    @Override // ng2
    public final void v() {
        int i;
        qx1 qx1Var = this.a;
        i = ((e) qx1Var).currentAccount;
        SharedPreferences sharedPreferences = wp7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + o48.p(qx1Var.q6, qx1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + o48.p(qx1Var.q6, qx1Var.c(), false), z2).apply();
        if (w51.a(qx1Var)) {
            w51.S(z ? 1 : 0, qx1Var.getResourceProvider(), qx1Var).j();
        }
        qx1Var.Rd(false);
    }

    @Override // ng2
    public final void w(int i) {
        qx1 qx1Var = this.a;
        if (i != 0) {
            qx1Var.getNotificationsController().H(qx1Var.q6, i, qx1Var.c());
            if (w51.a(qx1Var)) {
                w51.z(qx1Var, 5, i, qx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (qx1Var.getMessagesController().t2(qx1Var.q6, qx1Var.c(), null)) {
            qx1Var.Xc(true);
        }
        if (w51.a(qx1Var)) {
            w51.z(qx1Var, 4, i, qx1Var.getResourceProvider()).j();
        }
    }

    @Override // ng2
    public final void n() {
    }
}
