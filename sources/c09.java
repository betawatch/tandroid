// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c09 implements a22 {
    public final /* synthetic */ PopupNotificationActivity a;

    public c09(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // a22
    public final boolean B0() {
        return false;
    }

    @Override // a22
    public final boolean F0() {
        return false;
    }

    @Override // a22
    public final nx1 K() {
        return null;
    }

    @Override // a22
    public final boolean Y0() {
        return false;
    }

    @Override // a22
    public final boolean a0() {
        return true;
    }

    @Override // a22
    public final boolean d() {
        return false;
    }

    @Override // a22
    public final int e() {
        return 0;
    }

    @Override // a22
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // a22
    public final void i1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        fi7 fi7Var = popupNotificationActivity.U;
        if (fi7Var != null) {
            pq7.v1(fi7Var.K1).U4(0, popupNotificationActivity.O, fi7.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override // a22
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.e0;
        if (popupNotificationActivity.U == null) {
            return;
        }
        int i3 = popupNotificationActivity.W;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.W);
        }
        pq7.v1(popupNotificationActivity.U.K1).v3(fi7.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.i1(), Math.max(0, popupNotificationActivity.U.i1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override // a22
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override // a22
    public final int w0() {
        return 0;
    }

    @Override // a22
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override // a22
    public final boolean z0(long j) {
        return false;
    }

    @Override // a22
    public final void A1() {
    }

    @Override // a22
    public final void B1() {
    }

    @Override // a22
    public final void C() {
    }

    @Override // a22
    public final void E0() {
    }

    @Override // a22
    public final void H0() {
    }

    @Override // a22
    public final void J0() {
    }

    @Override // a22
    public final void K0() {
    }

    @Override // a22
    public final void M() {
    }

    @Override // a22
    public final void a() {
    }

    @Override // a22
    public final void a1() {
    }

    @Override // a22
    public final void c() {
    }

    @Override // a22
    public final void f0() {
    }

    @Override // a22
    public final void h() {
    }

    @Override // a22
    public final void h0() {
    }

    @Override // a22
    public final void k0() {
    }

    @Override // a22
    public final void l1() {
    }

    @Override // a22
    public final void m() {
    }

    @Override // a22
    public final void n() {
    }

    @Override // a22
    public final void n1() {
    }

    @Override // a22
    public final void w() {
    }

    @Override // a22
    public final void z1() {
    }

    @Override // a22
    public final void W0(CharSequence charSequence) {
    }

    @Override // a22
    public final void i(float f) {
    }

    @Override // a22
    public final void l(boolean z) {
    }

    @Override // a22
    public final void m1(int i) {
    }

    @Override // a22
    public final void v0(int i) {
    }

    @Override // a22
    public final void v1(boolean z) {
    }

    @Override // a22
    public final void x(boolean z) {
    }

    @Override // a22
    public final void t(float f, int i) {
    }

    @Override // a22
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // a22
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // a22
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
