// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ur1 implements re2 {
    public final /* synthetic */ zv1 a;

    public ur1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // re2
    public final void dismiss() {
        this.a.k0.U(null, null);
    }

    @Override // re2
    public final void l() {
        zv1 zv1Var = this.a;
        zv1Var.Kc(true);
        j41.A(zv1Var, zv1Var.getMessagesController().r2(zv1Var.m6, zv1Var.c(), null), zv1Var.Ia).j();
    }

    @Override // re2
    public final void n() {
        zv1 zv1Var = this.a;
        if (zv1Var.m6 == 0 || zv1Var.h4 == 3) {
            return;
        }
        if (zv1Var.f != null) {
            zv1Var.getMessagesController().l4(zv1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zv1Var.m6);
        if (zv1Var.c() != 0) {
            bundle.putLong("topic_id", zv1Var.c());
        }
        zv1Var.presentFragment(new b69(bundle, zv1Var.Ia));
    }

    @Override // re2
    public final void o() {
        int i;
        zv1 zv1Var = this.a;
        i = ((e) zv1Var).currentAccount;
        SharedPreferences sharedPreferences = pk7.u1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + vy7.p(zv1Var.m6, zv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + vy7.p(zv1Var.m6, zv1Var.c(), false), z2).apply();
        if (j41.a(zv1Var)) {
            j41.S(z ? 1 : 0, zv1Var.getResourceProvider(), zv1Var).j();
        }
        zv1Var.Dd(false);
    }

    @Override // re2
    public final void t(int i) {
        zv1 zv1Var = this.a;
        if (i != 0) {
            zv1Var.getNotificationsController().H(zv1Var.m6, i, zv1Var.c());
            if (j41.a(zv1Var)) {
                j41.z(zv1Var, 5, i, zv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (zv1Var.getMessagesController().r2(zv1Var.m6, zv1Var.c(), null)) {
            zv1Var.Kc(true);
        }
        if (j41.a(zv1Var)) {
            j41.z(zv1Var, 4, i, zv1Var.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void g() {
    }
}
