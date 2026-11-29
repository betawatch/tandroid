// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tr1 implements td2 {
    public final /* synthetic */ zv1 a;

    public tr1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // td2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // td2
    public final void m() {
        zv1 zv1Var = this.a;
        zv1Var.Ic(true);
        d41.A(zv1Var, zv1Var.getMessagesController().q2(zv1Var.l6, zv1Var.c(), null), zv1Var.Ca).j();
    }

    @Override // td2
    public final void n() {
        zv1 zv1Var = this.a;
        if (zv1Var.l6 == 0 || zv1Var.g4 == 3) {
            return;
        }
        if (zv1Var.f != null) {
            zv1Var.getMessagesController().j4(zv1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zv1Var.l6);
        if (zv1Var.c() != 0) {
            bundle.putLong("topic_id", zv1Var.c());
        }
        zv1Var.presentFragment(new px8(bundle, zv1Var.Ca));
    }

    @Override // td2
    public final void r() {
        int i;
        zv1 zv1Var = this.a;
        i = ((e) zv1Var).currentAccount;
        SharedPreferences sharedPreferences = ye7.t1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + nr7.p(zv1Var.l6, zv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + nr7.p(zv1Var.l6, zv1Var.c(), false), z2).apply();
        if (d41.a(zv1Var)) {
            d41.S(z ? 1 : 0, zv1Var.getResourceProvider(), zv1Var).j();
        }
        zv1Var.zd(false);
    }

    @Override // td2
    public final void t(int i) {
        zv1 zv1Var = this.a;
        if (i != 0) {
            zv1Var.getNotificationsController().H(zv1Var.l6, i, zv1Var.c());
            if (d41.a(zv1Var)) {
                d41.z(zv1Var, 5, i, zv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (zv1Var.getMessagesController().q2(zv1Var.l6, zv1Var.c(), null)) {
            zv1Var.Ic(true);
        }
        if (d41.a(zv1Var)) {
            d41.z(zv1Var, 4, i, zv1Var.getResourceProvider()).j();
        }
    }

    @Override // td2
    public final void l() {
    }
}
