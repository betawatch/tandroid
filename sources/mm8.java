// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mm8 implements az1 {
    public final /* synthetic */ PopupNotificationActivity a;

    public mm8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // az1
    public final int E0() {
        return 0;
    }

    @Override // az1
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // az1
    public final boolean H0(long j) {
        return false;
    }

    @Override // az1
    public final boolean L0() {
        return false;
    }

    @Override // az1
    public final ru1 R() {
        return null;
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    @Override // az1
    public final boolean e0() {
        return true;
    }

    @Override // az1
    public final boolean e1() {
        return false;
    }

    @Override // az1
    public final boolean g() {
        return false;
    }

    @Override // az1
    public final int j() {
        return 0;
    }

    @Override // az1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // az1
    public final void o1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        a77 a77Var = popupNotificationActivity.R;
        if (a77Var != null) {
            ef7.s1(a77Var.K1).P4(0, popupNotificationActivity.L, a77.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        ef7.s1(popupNotificationActivity.R.K1).r3(a77.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.e1(), Math.max(0, popupNotificationActivity.R.e1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // az1
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override // az1
    public final void B1() {
    }

    @Override // az1
    public final void C() {
    }

    @Override // az1
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void D1() {
    }

    @Override // az1
    public final void E1(boolean z) {
    }

    @Override // az1
    public final void J() {
    }

    @Override // az1
    public final void O1() {
    }

    @Override // az1
    public final void P1() {
    }

    @Override // az1
    public final void S0() {
    }

    @Override // az1
    public final void S1() {
    }

    @Override // az1
    public final void V() {
    }

    @Override // az1
    public final void W0() {
    }

    @Override // az1
    public final void X0() {
    }

    @Override // az1
    public final void Z0() {
    }

    @Override // az1
    public final void a() {
    }

    @Override // az1
    public final void d1(CharSequence charSequence) {
    }

    @Override // az1
    public final void e() {
    }

    @Override // az1
    public final void f0() {
    }

    @Override // az1
    public final void g1() {
    }

    @Override // az1
    public final void i0() {
    }

    @Override // az1
    public final void m0() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void o(float f) {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void w() {
    }

    @Override // az1
    public final void z0(int i) {
    }

    @Override // az1
    public final void B(float f, int i) {
    }

    @Override // az1
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // az1
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // az1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
