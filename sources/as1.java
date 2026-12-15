// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class as1 implements re2 {
    public final /* synthetic */ gw1 a;

    public as1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // re2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // re2
    public final void k() {
        gw1 gw1Var = this.a;
        gw1Var.Gc(true);
        m41.A(gw1Var, gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null), gw1Var.Ga).j();
    }

    @Override // re2
    public final void l() {
        gw1 gw1Var = this.a;
        if (gw1Var.l6 == 0 || gw1Var.g4 == 3) {
            return;
        }
        if (gw1Var.f != null) {
            gw1Var.getMessagesController().j4(gw1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", gw1Var.l6);
        if (gw1Var.c() != 0) {
            bundle.putLong("topic_id", gw1Var.c());
        }
        gw1Var.presentFragment(new h49(bundle, gw1Var.Ga));
    }

    @Override // re2
    public final void p() {
        int i;
        gw1 gw1Var = this.a;
        i = ((e) gw1Var).currentAccount;
        SharedPreferences sharedPreferences = oj7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + sx7.p(gw1Var.l6, gw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + sx7.p(gw1Var.l6, gw1Var.c(), false), z2).apply();
        if (m41.a(gw1Var)) {
            m41.S(z ? 1 : 0, gw1Var.getResourceProvider(), gw1Var).j();
        }
        gw1Var.zd(false);
    }

    @Override // re2
    public final void t(int i) {
        gw1 gw1Var = this.a;
        if (i != 0) {
            gw1Var.getNotificationsController().H(gw1Var.l6, i, gw1Var.c());
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 5, i, gw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null)) {
            gw1Var.Gc(true);
        }
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 4, i, gw1Var.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void j() {
    }
}
