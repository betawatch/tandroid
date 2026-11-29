// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ml8 implements xz1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public ml8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // xz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // xz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // xz1
    public final boolean H0() {
        return false;
    }

    @Override // xz1
    public final ov1 J() {
        return null;
    }

    @Override // xz1
    public final boolean S0() {
        return false;
    }

    @Override // xz1
    public final boolean V() {
        return true;
    }

    @Override // xz1
    public final boolean d1() {
        return false;
    }

    @Override // xz1
    public final boolean g() {
        return false;
    }

    @Override // xz1
    public final int j() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // xz1
    public final void o1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        s67 s67Var = popupNotificationActivity.R;
        if (s67Var != null) {
            ye7.t1(s67Var.K1).Q4(0, popupNotificationActivity.L, s67.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // xz1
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
        ye7.t1(popupNotificationActivity.R.K1).s3(s67.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.e1(), Math.max(0, popupNotificationActivity.R.e1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // xz1
    public final int z0() {
        return 0;
    }

    @Override // xz1
    public final void B() {
    }

    @Override // xz1
    public final void B1() {
    }

    @Override // xz1
    public final void D1() {
    }

    @Override // xz1
    public final void I() {
    }

    @Override // xz1
    public final void O1() {
    }

    @Override // xz1
    public final void P1() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void R0() {
    }

    @Override // xz1
    public final void S1() {
    }

    @Override // xz1
    public final void V0() {
    }

    @Override // xz1
    public final void W0() {
    }

    @Override // xz1
    public final void Y0() {
    }

    @Override // xz1
    public final void a() {
    }

    @Override // xz1
    public final void e() {
    }

    @Override // xz1
    public final void e0() {
    }

    @Override // xz1
    public final void e1() {
    }

    @Override // xz1
    public final void f0() {
    }

    @Override // xz1
    public final void m0() {
    }

    @Override // xz1
    public final void n() {
    }

    @Override // xz1
    public final void r() {
    }

    @Override // xz1
    public final void v() {
    }

    @Override // xz1
    public final void C(boolean z) {
    }

    @Override // xz1
    public final void C1(int i) {
    }

    @Override // xz1
    public final void E1(boolean z) {
    }

    @Override // xz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // xz1
    public final void o(float f) {
    }

    @Override // xz1
    public final void p(boolean z) {
    }

    @Override // xz1
    public final void v0(int i) {
    }

    @Override // xz1
    public final void y(float f, int i) {
    }

    @Override // xz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // xz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // xz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
