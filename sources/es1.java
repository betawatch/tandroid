// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class es1 implements me2 {
    public final /* synthetic */ kw1 a;

    public es1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // me2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // me2
    public final void l() {
        kw1 kw1Var = this.a;
        kw1Var.Ic(true);
        m41.A(kw1Var, kw1Var.getMessagesController().p2(kw1Var.l6, kw1Var.c(), null), kw1Var.Da).j();
    }

    @Override // me2
    public final void n() {
        kw1 kw1Var = this.a;
        if (kw1Var.l6 == 0 || kw1Var.g4 == 3) {
            return;
        }
        if (kw1Var.f != null) {
            kw1Var.getMessagesController().j4(kw1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", kw1Var.l6);
        if (kw1Var.c() != 0) {
            bundle.putLong("topic_id", kw1Var.c());
        }
        kw1Var.presentFragment(new k39(bundle, kw1Var.Da));
    }

    @Override // me2
    public final void p() {
        int i;
        kw1 kw1Var = this.a;
        i = ((e) kw1Var).currentAccount;
        SharedPreferences sharedPreferences = xi7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + cx7.p(kw1Var.l6, kw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + cx7.p(kw1Var.l6, kw1Var.c(), false), z2).apply();
        if (m41.a(kw1Var)) {
            m41.S(z ? 1 : 0, kw1Var.getResourceProvider(), kw1Var).j();
        }
        kw1Var.Ad(false);
    }

    @Override // me2
    public final void t(int i) {
        kw1 kw1Var = this.a;
        if (i != 0) {
            kw1Var.getNotificationsController().H(kw1Var.l6, i, kw1Var.c());
            if (m41.a(kw1Var)) {
                m41.z(kw1Var, 5, i, kw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (kw1Var.getMessagesController().p2(kw1Var.l6, kw1Var.c(), null)) {
            kw1Var.Ic(true);
        }
        if (m41.a(kw1Var)) {
            m41.z(kw1Var, 4, i, kw1Var.getResourceProvider()).j();
        }
    }

    @Override // me2
    public final void h() {
    }
}
