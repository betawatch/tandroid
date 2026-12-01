// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ty4 implements mz1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ wy4 b;

    public ty4(wy4 wy4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = wy4Var;
        this.a = tL_starGiftUnique;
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
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // mz1
    public final dv1 J() {
        return null;
    }

    @Override // mz1
    public final boolean K0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        wy4 wy4Var = this.b;
        hn hnVar = wy4Var.r1;
        wy4Var.h1.a(this.a, bgc.h(wy4Var.a).e(), wy4Var.n1.getTextWithEntities(), ve6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        wy4Var.v1 = codePointCount;
        int i2 = wy4Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            hnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new rh2(this, (byte) 27));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        hnVar.c(ve6.E(i, ','), hnVar.getVisibility() == 0, true);
        if (hnVar.getVisibility() != 0) {
            hnVar.setVisibility(0);
            hnVar.setAlpha(0.0f);
            hnVar.setScaleX(0.5f);
            hnVar.setScaleY(0.5f);
        }
        hnVar.animate().setListener(null).cancel();
        hnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            aub.U(hnVar, ctb.p7, wy4Var.H0);
        } else {
            aub.U(hnVar, ctb.y6, wy4Var.H0);
        }
    }

    @Override // mz1
    public final boolean b0() {
        return true;
    }

    @Override // mz1
    public final void c1(CharSequence charSequence) {
        b(charSequence);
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
    public final TLRPC.Peer k() {
        return null;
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
    public final void e() {
    }

    @Override // mz1
    public final void e1() {
    }

    @Override // mz1
    public final void f0() {
    }

    @Override // mz1
    public final void j1() {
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
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // mz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // mz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
