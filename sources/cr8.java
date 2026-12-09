// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cr8 implements i02 {
    public final /* synthetic */ PopupNotificationActivity a;

    public cr8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // i02
    public final int E0() {
        return 0;
    }

    @Override // i02
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // i02
    public final zv1 I() {
        return null;
    }

    @Override // i02
    public final boolean L0(long j) {
        return false;
    }

    @Override // i02
    public final boolean Q0() {
        return false;
    }

    @Override // i02
    public final boolean V0() {
        return false;
    }

    @Override // i02
    public final boolean a0() {
        return true;
    }

    @Override // i02
    public final boolean e() {
        return false;
    }

    @Override // i02
    public final boolean g1() {
        return false;
    }

    @Override // i02
    public final int i() {
        return 0;
    }

    @Override // i02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // i02
    public final void s1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        pa7 pa7Var = popupNotificationActivity.R;
        if (pa7Var != null) {
            xi7.s1(pa7Var.K1).Q4(0, popupNotificationActivity.L, pa7.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // i02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        xi7.s1(popupNotificationActivity.R.K1).r3(pa7.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // i02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // i02
    public final void A() {
    }

    @Override // i02
    public final void A0(int i) {
    }

    @Override // i02
    public final void B(boolean z) {
    }

    @Override // i02
    public final void D1() {
    }

    @Override // i02
    public final void F1(int i) {
    }

    @Override // i02
    public final void H() {
    }

    @Override // i02
    public final void I1() {
    }

    @Override // i02
    public final void K() {
    }

    @Override // i02
    public final void P1(boolean z) {
    }

    @Override // i02
    public final void R1() {
    }

    @Override // i02
    public final void U0() {
    }

    @Override // i02
    public final void Y0() {
    }

    @Override // i02
    public final void Y1() {
    }

    @Override // i02
    public final void Z0() {
    }

    @Override // i02
    public final void a2() {
    }

    @Override // i02
    public final void b1() {
    }

    @Override // i02
    public final void c() {
    }

    @Override // i02
    public final void d() {
    }

    @Override // i02
    public final void f1(CharSequence charSequence) {
    }

    @Override // i02
    public final void i0() {
    }

    @Override // i02
    public final void k1() {
    }

    @Override // i02
    public final void l() {
    }

    @Override // i02
    public final void m0() {
    }

    @Override // i02
    public final void n(float f) {
    }

    @Override // i02
    public final void o(boolean z) {
    }

    @Override // i02
    public final void p() {
    }

    @Override // i02
    public final void s() {
    }

    @Override // i02
    public final void x0() {
    }

    @Override // i02
    public final void x(float f, int i) {
    }

    @Override // i02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // i02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // i02
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
