// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gt8 implements zz1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public gt8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // zz1
    public final pv1 D() {
        return null;
    }

    @Override // zz1
    public final boolean J0() {
        return false;
    }

    @Override // zz1
    public final void L0() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        dc7 dc7Var = popupNotificationActivity.U;
        if (dc7Var != null) {
            mk7.w1(dc7Var.K1).U4(0, popupNotificationActivity.O, dc7.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override // zz1
    public final boolean M() {
        return true;
    }

    @Override // zz1
    public final boolean d() {
        return false;
    }

    @Override // zz1
    public final int f() {
        return 0;
    }

    @Override // zz1
    public final ukc g() {
        return null;
    }

    @Override // zz1
    public final int i0() {
        return 0;
    }

    @Override // zz1
    public final TL_stories.StoryItem k0() {
        return null;
    }

    @Override // zz1
    public final boolean m0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean n0() {
        return false;
    }

    @Override // zz1
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.e0;
        if (popupNotificationActivity.U == null) {
            return;
        }
        int i3 = popupNotificationActivity.W;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.W);
        }
        mk7.w1(popupNotificationActivity.U.K1).u3(dc7.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.j1(), Math.max(0, popupNotificationActivity.U.j1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override // zz1
    public final i9d q() {
        return null;
    }

    @Override // zz1
    public final boolean t0() {
        return false;
    }

    @Override // zz1
    public final void A0() {
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void B0() {
    }

    @Override // zz1
    public final void D0() {
    }

    @Override // zz1
    public final void G() {
    }

    @Override // zz1
    public final void K0() {
    }

    @Override // zz1
    public final void O0() {
    }

    @Override // zz1
    public final void R0() {
    }

    @Override // zz1
    public final void T() {
    }

    @Override // zz1
    public final void U() {
    }

    @Override // zz1
    public final void V() {
    }

    @Override // zz1
    public final void a() {
    }

    @Override // zz1
    public final void b() {
    }

    @Override // zz1
    public final void h() {
    }

    @Override // zz1
    public final void l() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q1() {
    }

    @Override // zz1
    public final void u1() {
    }

    @Override // zz1
    public final void v1() {
    }

    @Override // zz1
    public final void x() {
    }

    @Override // zz1
    public final void I0(CharSequence charSequence) {
    }

    @Override // zz1
    public final void Q0(int i) {
    }

    @Override // zz1
    public final void X0(boolean z) {
    }

    @Override // zz1
    public final void f0(int i) {
    }

    @Override // zz1
    public final void i(float f) {
    }

    @Override // zz1
    public final void k(boolean z) {
    }

    @Override // zz1
    public final void y(boolean z) {
    }

    @Override // zz1
    public final void v(float f, int i) {
    }

    @Override // zz1
    public final void E0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zz1
    public final void o0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // zz1
    public final void i1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
