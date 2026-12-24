// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class st1 implements xg2 {
    public final /* synthetic */ yx1 a;

    public st1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override // xg2
    public final void dismiss() {
        this.a.n0.U(null, null);
    }

    @Override // xg2
    public final void q() {
        yx1 yx1Var = this.a;
        yx1Var.Tc(true);
        d61.A(yx1Var, yx1Var.getMessagesController().s2(yx1Var.p6, yx1Var.c(), null), yx1Var.Ma).j();
    }

    @Override // xg2
    public final void r() {
        yx1 yx1Var = this.a;
        if (yx1Var.p6 == 0 || yx1Var.k4 == 3) {
            return;
        }
        if (yx1Var.f != null) {
            yx1Var.getMessagesController().n4(yx1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yx1Var.p6);
        if (yx1Var.c() != 0) {
            bundle.putLong("topic_id", yx1Var.c());
        }
        yx1Var.presentFragment(new rc9(bundle, yx1Var.Ma));
    }

    @Override // xg2
    public final void w() {
        int i;
        yx1 yx1Var = this.a;
        i = ((e) yx1Var).currentAccount;
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + h58.p(yx1Var.p6, yx1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + h58.p(yx1Var.p6, yx1Var.c(), false), z2).apply();
        if (d61.a(yx1Var)) {
            d61.S(z ? 1 : 0, yx1Var.getResourceProvider(), yx1Var).j();
        }
        yx1Var.Md(false);
    }

    @Override // xg2
    public final void x(int i) {
        yx1 yx1Var = this.a;
        if (i != 0) {
            yx1Var.getNotificationsController().H(yx1Var.p6, i, yx1Var.c());
            if (d61.a(yx1Var)) {
                d61.z(yx1Var, 5, i, yx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (yx1Var.getMessagesController().s2(yx1Var.p6, yx1Var.c(), null)) {
            yx1Var.Tc(true);
        }
        if (d61.a(yx1Var)) {
            d61.z(yx1Var, 4, i, yx1Var.getResourceProvider()).j();
        }
    }

    @Override // xg2
    public final void a() {
    }
}
