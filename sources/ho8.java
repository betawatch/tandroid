// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ho8 implements a02 {
    public final /* synthetic */ PopupNotificationActivity a;

    public ho8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // a02
    public final int D0() {
        return 0;
    }

    @Override // a02
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // a02
    public final boolean F0(long j) {
        return false;
    }

    @Override // a02
    public final boolean H0() {
        return false;
    }

    @Override // a02
    public final rv1 J() {
        return null;
    }

    @Override // a02
    public final boolean S0() {
        return false;
    }

    @Override // a02
    public final boolean b0() {
        return true;
    }

    @Override // a02
    public final boolean d1() {
        return false;
    }

    @Override // a02
    public final boolean f() {
        return false;
    }

    @Override // a02
    public final int j() {
        return 0;
    }

    @Override // a02
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // a02
    public final void o1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        u87 u87Var = popupNotificationActivity.R;
        if (u87Var != null) {
            ah7.s1(u87Var.K1).Q4(0, popupNotificationActivity.L, u87.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // a02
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
        ah7.s1(popupNotificationActivity.R.K1).r3(u87.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // a02
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // a02
    public final void B() {
    }

    @Override // a02
    public final void B1() {
    }

    @Override // a02
    public final void C(boolean z) {
    }

    @Override // a02
    public final void C1(int i) {
    }

    @Override // a02
    public final void D1() {
    }

    @Override // a02
    public final void E1(boolean z) {
    }

    @Override // a02
    public final void I() {
    }

    @Override // a02
    public final void O1() {
    }

    @Override // a02
    public final void P1() {
    }

    @Override // a02
    public final void R() {
    }

    @Override // a02
    public final void R0() {
    }

    @Override // a02
    public final void S1() {
    }

    @Override // a02
    public final void V0() {
    }

    @Override // a02
    public final void W0() {
    }

    @Override // a02
    public final void Y0() {
    }

    @Override // a02
    public final void a() {
    }

    @Override // a02
    public final void c1(CharSequence charSequence) {
    }

    @Override // a02
    public final void e() {
    }

    @Override // a02
    public final void e0() {
    }

    @Override // a02
    public final void e1() {
    }

    @Override // a02
    public final void f0() {
    }

    @Override // a02
    public final void m() {
    }

    @Override // a02
    public final void n(float f) {
    }

    @Override // a02
    public final void o(boolean z) {
    }

    @Override // a02
    public final void p0() {
    }

    @Override // a02
    public final void q() {
    }

    @Override // a02
    public final void t() {
    }

    @Override // a02
    public final void z0(int i) {
    }

    @Override // a02
    public final void y(float f, int i) {
    }

    @Override // a02
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // a02
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // a02
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
