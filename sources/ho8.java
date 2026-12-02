// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ho8 implements zz1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public ho8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // zz1
    public final int D0() {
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
    public final boolean H0() {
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
    public final boolean f() {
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
    public final void o1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        t87 t87Var = popupNotificationActivity.R;
        if (t87Var != null) {
            zg7.s1(t87Var.K1).O4(0, popupNotificationActivity.L, t87.B0(popupNotificationActivity.R.k), 0L, null);
        }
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
        zg7.s1(popupNotificationActivity.R.K1).q3(t87.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.e1(), Math.max(0, popupNotificationActivity.R.e1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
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
    public final void B1() {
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
    public final void O1() {
    }

    @Override // zz1
    public final void P1() {
    }

    @Override // zz1
    public final void R() {
    }

    @Override // zz1
    public final void R0() {
    }

    @Override // zz1
    public final void S1() {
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
    public final void a() {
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
    public final void t() {
    }

    @Override // zz1
    public final void z0(int i) {
    }

    @Override // zz1
    public final void y(float f, int i) {
    }

    @Override // zz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
