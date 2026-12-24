// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ot8 implements xz1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public ot8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // xz1
    public final boolean C0() {
        return false;
    }

    @Override // xz1
    public final boolean F0() {
        return false;
    }

    @Override // xz1
    public final ov1 I() {
        return null;
    }

    @Override // xz1
    public final boolean M() {
        return true;
    }

    @Override // xz1
    public final boolean W0() {
        return false;
    }

    @Override // xz1
    public final boolean f() {
        return false;
    }

    @Override // xz1
    public final int g() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer h() {
        return null;
    }

    @Override // xz1
    public final void h1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        fc7 fc7Var = popupNotificationActivity.R;
        if (fc7Var != null) {
            pk7.u1(fc7Var.K1).S4(0, popupNotificationActivity.L, fc7.E0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // xz1
    public final int m0() {
        return 0;
    }

    @Override // xz1
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override // xz1
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        pk7.u1(popupNotificationActivity.R.K1).t3(fc7.E0(popupNotificationActivity.R.k), popupNotificationActivity.R.i1(), Math.max(0, popupNotificationActivity.R.i1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // xz1
    public final boolean u0(long j) {
        return false;
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override // xz1
    public final void E0() {
    }

    @Override // xz1
    public final void F() {
    }

    @Override // xz1
    public final void H1() {
    }

    @Override // xz1
    public final void I0() {
    }

    @Override // xz1
    public final void J() {
    }

    @Override // xz1
    public final void K0() {
    }

    @Override // xz1
    public final void M0() {
    }

    @Override // xz1
    public final void Q() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void T() {
    }

    @Override // xz1
    public final void c() {
    }

    @Override // xz1
    public final void d() {
    }

    @Override // xz1
    public final void d1() {
    }

    @Override // xz1
    public final void k1() {
    }

    @Override // xz1
    public final void l() {
    }

    @Override // xz1
    public final void m1() {
    }

    @Override // xz1
    public final void p() {
    }

    @Override // xz1
    public final void s() {
    }

    @Override // xz1
    public final void w1() {
    }

    @Override // xz1
    public final void y() {
    }

    @Override // xz1
    public final void z1() {
    }

    @Override // xz1
    public final void A(boolean z) {
    }

    @Override // xz1
    public final void O0(CharSequence charSequence) {
    }

    @Override // xz1
    public final void j0(int i) {
    }

    @Override // xz1
    public final void l1(int i) {
    }

    @Override // xz1
    public final void m(float f) {
    }

    @Override // xz1
    public final void n(boolean z) {
    }

    @Override // xz1
    public final void n1(boolean z) {
    }

    @Override // xz1
    public final void x(float f, int i) {
    }

    @Override // xz1
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // xz1
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // xz1
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
