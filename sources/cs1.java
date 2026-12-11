// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cs1 implements le2 {
    public final /* synthetic */ hw1 a;

    public cs1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // le2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // le2
    public final void m() {
        hw1 hw1Var = this.a;
        hw1Var.Jc(true);
        m41.A(hw1Var, hw1Var.getMessagesController().p2(hw1Var.l6, hw1Var.c(), null), hw1Var.Ha).j();
    }

    @Override // le2
    public final void n() {
        hw1 hw1Var = this.a;
        if (hw1Var.l6 == 0 || hw1Var.g4 == 3) {
            return;
        }
        if (hw1Var.f != null) {
            hw1Var.getMessagesController().j4(hw1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", hw1Var.l6);
        if (hw1Var.c() != 0) {
            bundle.putLong("topic_id", hw1Var.c());
        }
        hw1Var.presentFragment(new z29(bundle, hw1Var.Ha));
    }

    @Override // le2
    public final void q() {
        int i;
        hw1 hw1Var = this.a;
        i = ((e) hw1Var).currentAccount;
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + pw7.p(hw1Var.l6, hw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + pw7.p(hw1Var.l6, hw1Var.c(), false), z2).apply();
        if (m41.a(hw1Var)) {
            m41.S(z ? 1 : 0, hw1Var.getResourceProvider(), hw1Var).j();
        }
        hw1Var.Bd(false);
    }

    @Override // le2
    public final void s(int i) {
        hw1 hw1Var = this.a;
        if (i != 0) {
            hw1Var.getNotificationsController().H(hw1Var.l6, i, hw1Var.c());
            if (m41.a(hw1Var)) {
                m41.z(hw1Var, 5, i, hw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (hw1Var.getMessagesController().p2(hw1Var.l6, hw1Var.c(), null)) {
            hw1Var.Jc(true);
        }
        if (m41.a(hw1Var)) {
            m41.z(hw1Var, 4, i, hw1Var.getResourceProvider()).j();
        }
    }

    @Override // le2
    public final void h() {
    }
}
