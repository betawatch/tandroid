// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rn8 implements mz1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public rn8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // mz1
    public final int B0() {
        return 0;
    }

    @Override // mz1
    public final TL_stories.StoryItem C0() {
        return null;
    }

    @Override // mz1
    public final boolean E0(long j) {
        return false;
    }

    @Override // mz1
    public final boolean G0() {
        return false;
    }

    @Override // mz1
    public final dv1 J() {
        return null;
    }

    @Override // mz1
    public final boolean K0() {
        return false;
    }

    @Override // mz1
    public final boolean b0() {
        return true;
    }

    @Override // mz1
    public final boolean d1() {
        return false;
    }

    @Override // mz1
    public final boolean i() {
        return false;
    }

    @Override // mz1
    public final int j() {
        return 0;
    }

    @Override // mz1
    public final void j1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        a87 a87Var = popupNotificationActivity.R;
        if (a87Var != null) {
            fg7.s1(a87Var.K1).P4(0, popupNotificationActivity.L, a87.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // mz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // mz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        fg7.s1(popupNotificationActivity.R.K1).r3(a87.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.e1(), Math.max(0, popupNotificationActivity.R.e1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // mz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // mz1
    public final void A1() {
    }

    @Override // mz1
    public final void B() {
    }

    @Override // mz1
    public final void C(boolean z) {
    }

    @Override // mz1
    public final void E1(boolean z) {
    }

    @Override // mz1
    public final void G1() {
    }

    @Override // mz1
    public final void H1() {
    }

    @Override // mz1
    public final void I() {
    }

    @Override // mz1
    public final void I0() {
    }

    @Override // mz1
    public final void L() {
    }

    @Override // mz1
    public final void O0() {
    }

    @Override // mz1
    public final void R1() {
    }

    @Override // mz1
    public final void W0() {
    }

    @Override // mz1
    public final void Y0() {
    }

    @Override // mz1
    public final void a() {
    }

    @Override // mz1
    public final void c0() {
    }

    @Override // mz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // mz1
    public final void e() {
    }

    @Override // mz1
    public final void e1() {
    }

    @Override // mz1
    public final void f0() {
    }

    @Override // mz1
    public final void n() {
    }

    @Override // mz1
    public final void n0() {
    }

    @Override // mz1
    public final void o(float f) {
    }

    @Override // mz1
    public final void p(boolean z) {
    }

    @Override // mz1
    public final void r() {
    }

    @Override // mz1
    public final void s1() {
    }

    @Override // mz1
    public final void v() {
    }

    @Override // mz1
    public final void v1(int i) {
    }

    @Override // mz1
    public final void z0(int i) {
    }

    @Override // mz1
    public final void y(float f, int i) {
    }

    @Override // mz1
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // mz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // mz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
