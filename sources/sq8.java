// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sq8 implements e02 {
    public final /* synthetic */ PopupNotificationActivity a;

    public sq8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // e02
    public final int E0() {
        return 0;
    }

    @Override // e02
    public final wv1 I() {
        return null;
    }

    @Override // e02
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override // e02
    public final boolean M0(long j) {
        return false;
    }

    @Override // e02
    public final boolean R0() {
        return false;
    }

    @Override // e02
    public final boolean W0() {
        return false;
    }

    @Override // e02
    public final boolean a0() {
        return true;
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final boolean h1() {
        return false;
    }

    @Override // e02
    public final int i() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // e02
    public final void t1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ca7 ca7Var = popupNotificationActivity.R;
        if (ca7Var != null) {
            li7.s1(ca7Var.K1).Q4(0, popupNotificationActivity.L, ca7.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // e02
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
        li7.s1(popupNotificationActivity.R.K1).r3(ca7.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // e02
    public final void A() {
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void D0(int i) {
    }

    @Override // e02
    public final void E1() {
    }

    @Override // e02
    public final void K() {
    }

    @Override // e02
    public final void O1(int i) {
    }

    @Override // e02
    public final void P1() {
    }

    @Override // e02
    public final void Q1(boolean z) {
    }

    @Override // e02
    public final void V0() {
    }

    @Override // e02
    public final void X1() {
    }

    @Override // e02
    public final void Z0() {
    }

    @Override // e02
    public final void Z1() {
    }

    @Override // e02
    public final void a1() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void c1() {
    }

    @Override // e02
    public final void c2() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void g1(CharSequence charSequence) {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void l1() {
    }

    @Override // e02
    public final void m(float f) {
    }

    @Override // e02
    public final void o(boolean z) {
    }

    @Override // e02
    public final void o0() {
    }

    @Override // e02
    public final void p() {
    }

    @Override // e02
    public final void s() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // e02
    public final void x(float f, int i) {
    }

    @Override // e02
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // e02
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
