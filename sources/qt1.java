// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qt1 implements vg2 {
    public final /* synthetic */ wx1 a;

    public qt1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override // vg2
    public final void dismiss() {
        this.a.n0.U(null, null);
    }

    @Override // vg2
    public final void q() {
        wx1 wx1Var = this.a;
        wx1Var.Uc(true);
        b61.A(wx1Var, wx1Var.getMessagesController().t2(wx1Var.p6, wx1Var.c(), null), wx1Var.Ma).j();
    }

    @Override // vg2
    public final void r() {
        wx1 wx1Var = this.a;
        if (wx1Var.p6 == 0 || wx1Var.k4 == 3) {
            return;
        }
        if (wx1Var.f != null) {
            wx1Var.getMessagesController().o4(wx1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", wx1Var.p6);
        if (wx1Var.c() != 0) {
            bundle.putLong("topic_id", wx1Var.c());
        }
        wx1Var.presentFragment(new sb9(bundle, wx1Var.Ma));
    }

    @Override // vg2
    public final void w() {
        int i;
        wx1 wx1Var = this.a;
        i = ((e) wx1Var).currentAccount;
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + t48.p(wx1Var.p6, wx1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + t48.p(wx1Var.p6, wx1Var.c(), false), z2).apply();
        if (b61.a(wx1Var)) {
            b61.S(z ? 1 : 0, wx1Var.getResourceProvider(), wx1Var).j();
        }
        wx1Var.Nd(false);
    }

    @Override // vg2
    public final void x(int i) {
        wx1 wx1Var = this.a;
        if (i != 0) {
            wx1Var.getNotificationsController().H(wx1Var.p6, i, wx1Var.c());
            if (b61.a(wx1Var)) {
                b61.z(wx1Var, 5, i, wx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (wx1Var.getMessagesController().t2(wx1Var.p6, wx1Var.c(), null)) {
            wx1Var.Uc(true);
        }
        if (b61.a(wx1Var)) {
            b61.z(wx1Var, 4, i, wx1Var.getResourceProvider()).j();
        }
    }

    @Override // vg2
    public final void a() {
    }
}
