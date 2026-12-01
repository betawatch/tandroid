// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gr1 implements qd2 {
    public final /* synthetic */ ov1 a;

    public gr1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // qd2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // qd2
    public final void i() {
        ov1 ov1Var = this.a;
        ov1Var.Fc(true);
        p31.A(ov1Var, ov1Var.getMessagesController().p2(ov1Var.l6, ov1Var.c(), null), ov1Var.Da).j();
    }

    @Override // qd2
    public final void o() {
        ov1 ov1Var = this.a;
        if (ov1Var.l6 == 0 || ov1Var.g4 == 3) {
            return;
        }
        if (ov1Var.f != null) {
            ov1Var.getMessagesController().i4(ov1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ov1Var.l6);
        if (ov1Var.c() != 0) {
            bundle.putLong("topic_id", ov1Var.c());
        }
        ov1Var.presentFragment(new rz8(bundle, ov1Var.Da));
    }

    @Override // qd2
    public final void p() {
        int i;
        ov1 ov1Var = this.a;
        i = ((e) ov1Var).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + ot7.p(ov1Var.l6, ov1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + ot7.p(ov1Var.l6, ov1Var.c(), false), z2).apply();
        if (p31.a(ov1Var)) {
            p31.S(z ? 1 : 0, ov1Var.getResourceProvider(), ov1Var).j();
        }
        ov1Var.wd(false);
    }

    @Override // qd2
    public final void r(int i) {
        ov1 ov1Var = this.a;
        if (i != 0) {
            ov1Var.getNotificationsController().H(ov1Var.l6, i, ov1Var.c());
            if (p31.a(ov1Var)) {
                p31.z(ov1Var, 5, i, ov1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (ov1Var.getMessagesController().p2(ov1Var.l6, ov1Var.c(), null)) {
            ov1Var.Fc(true);
        }
        if (p31.a(ov1Var)) {
            p31.z(ov1Var, 4, i, ov1Var.getResourceProvider()).j();
        }
    }

    @Override // qd2
    public final void h() {
    }
}
