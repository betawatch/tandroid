// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bs1 implements he2, mu1 {
    public final /* synthetic */ yv1 a;

    public /* synthetic */ bs1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // he2
    public final void dismiss() {
        this.a.n0.V(null, null);
    }

    @Override // he2
    public final void p() {
        yv1 yv1Var = this.a;
        yv1Var.Zc(true);
        v41.A(yv1Var, yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null), yv1Var.Na).j();
    }

    @Override // he2
    public final void r() {
        yv1 yv1Var = this.a;
        if (yv1Var.q6 == 0 || yv1Var.k4 == 3) {
            return;
        }
        if (yv1Var.f != null) {
            yv1Var.getMessagesController().n4(yv1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yv1Var.q6);
        if (yv1Var.b() != 0) {
            bundle.putLong("topic_id", yv1Var.b());
        }
        yv1Var.presentFragment(new j59(bundle, yv1Var.Na));
    }

    @Override // mu1
    public final void u(String str) {
        this.a.Da(str, false);
    }

    @Override // mu1
    public final void v(int i) {
        this.a.l(i, 0, true, 0, true, 0);
    }

    @Override // he2
    public final void w() {
        int i;
        yv1 yv1Var = this.a;
        i = ((e) yv1Var).currentAccount;
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + dz7.p(yv1Var.q6, yv1Var.b(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + dz7.p(yv1Var.q6, yv1Var.b(), false), z2).apply();
        if (v41.a(yv1Var)) {
            v41.S(z ? 1 : 0, yv1Var.getResourceProvider(), yv1Var).j();
        }
        yv1Var.Td(false);
    }

    @Override // he2
    public final void z(int i) {
        yv1 yv1Var = this.a;
        if (i != 0) {
            yv1Var.getNotificationsController().H(yv1Var.q6, i, yv1Var.b());
            if (v41.a(yv1Var)) {
                v41.z(yv1Var, 5, i, yv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null)) {
            yv1Var.Zc(true);
        }
        if (v41.a(yv1Var)) {
            v41.z(yv1Var, 4, i, yv1Var.getResourceProvider()).j();
        }
    }

    @Override // he2
    public final void n() {
    }

    @Override // mu1
    public final void f(boolean z, boolean z2) {
    }
}
