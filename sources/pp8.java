// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pp8 implements zz1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public pp8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // zz1
    public final int A0() {
        return 0;
    }

    @Override // zz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // zz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean G0() {
        return false;
    }

    @Override // zz1
    public final qv1 J() {
        return null;
    }

    @Override // zz1
    public final boolean S0() {
        return false;
    }

    @Override // zz1
    public final boolean b0() {
        return true;
    }

    @Override // zz1
    public final boolean d1() {
        return false;
    }

    @Override // zz1
    public final void h1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        e97 e97Var = popupNotificationActivity.R;
        if (e97Var != null) {
            kh7.s1(e97Var.K1).Q4(0, popupNotificationActivity.L, e97.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // zz1
    public final boolean i() {
        return false;
    }

    @Override // zz1
    public final int j() {
        return 0;
    }

    @Override // zz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // zz1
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
        kh7.s1(popupNotificationActivity.R.K1).r3(e97.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // zz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void C(boolean z) {
    }

    @Override // zz1
    public final void C1(int i) {
    }

    @Override // zz1
    public final void D1() {
    }

    @Override // zz1
    public final void E1(boolean z) {
    }

    @Override // zz1
    public final void I() {
    }

    @Override // zz1
    public final void I1() {
    }

    @Override // zz1
    public final void L() {
    }

    @Override // zz1
    public final void M0() {
    }

    @Override // zz1
    public final void P1() {
    }

    @Override // zz1
    public final void R1() {
    }

    @Override // zz1
    public final void V0() {
    }

    @Override // zz1
    public final void W0() {
    }

    @Override // zz1
    public final void Y0() {
    }

    @Override // zz1
    public final void c() {
    }

    @Override // zz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // zz1
    public final void e() {
    }

    @Override // zz1
    public final void e0() {
    }

    @Override // zz1
    public final void e1() {
    }

    @Override // zz1
    public final void f0() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // zz1
    public final void n(float f) {
    }

    @Override // zz1
    public final void o(boolean z) {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q() {
    }

    @Override // zz1
    public final void v() {
    }

    @Override // zz1
    public final void y1() {
    }

    @Override // zz1
    public final void z0(int i) {
    }

    @Override // zz1
    public final void y(float f, int i) {
    }

    @Override // zz1
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
