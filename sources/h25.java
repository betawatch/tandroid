// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h25 implements xz1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ k25 b;

    public h25(k25 k25Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = k25Var;
        this.a = tL_starGiftUnique;
    }

    @Override // xz1
    public final boolean C0() {
        return false;
    }

    @Override // xz1
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // xz1
    public final boolean F0() {
        return false;
    }

    @Override // xz1
    public final ov1 I() {
        return null;
    }

    @Override // xz1
    public final boolean M() {
        return true;
    }

    @Override // xz1
    public final void O0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // xz1
    public final boolean W0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        k25 k25Var = this.b;
        jo joVar = k25Var.r1;
        k25Var.h1.a(this.a, znc.h(k25Var.a).e(), k25Var.n1.getTextWithEntities(), wi6.M0(2131749623, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        k25Var.v1 = codePointCount;
        int i2 = k25Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xx4((Object) this, (byte) 3));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        joVar.c(wi6.E(i, ','), joVar.getVisibility() == 0, true);
        if (joVar.getVisibility() != 0) {
            joVar.setVisibility(0);
            joVar.setAlpha(0.0f);
            joVar.setScaleX(0.5f);
            joVar.setScaleY(0.5f);
        }
        joVar.animate().setListener(null).cancel();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            r1c.U(joVar, p0c.j7, k25Var.H0);
        } else {
            r1c.U(joVar, p0c.s6, k25Var.H0);
        }
    }

    @Override // xz1
    public final boolean f() {
        return false;
    }

    @Override // xz1
    public final int g() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer h() {
        return null;
    }

    @Override // xz1
    public final int m0() {
        return 0;
    }

    @Override // xz1
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override // xz1
    public final boolean u0(long j) {
        return false;
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override // xz1
    public final void E0() {
    }

    @Override // xz1
    public final void F() {
    }

    @Override // xz1
    public final void H1() {
    }

    @Override // xz1
    public final void I0() {
    }

    @Override // xz1
    public final void J() {
    }

    @Override // xz1
    public final void K0() {
    }

    @Override // xz1
    public final void M0() {
    }

    @Override // xz1
    public final void Q() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void T() {
    }

    @Override // xz1
    public final void c() {
    }

    @Override // xz1
    public final void d() {
    }

    @Override // xz1
    public final void d1() {
    }

    @Override // xz1
    public final void h1() {
    }

    @Override // xz1
    public final void k1() {
    }

    @Override // xz1
    public final void l() {
    }

    @Override // xz1
    public final void m1() {
    }

    @Override // xz1
    public final void p() {
    }

    @Override // xz1
    public final void s() {
    }

    @Override // xz1
    public final void w1() {
    }

    @Override // xz1
    public final void y() {
    }

    @Override // xz1
    public final void z1() {
    }

    @Override // xz1
    public final void A(boolean z) {
    }

    @Override // xz1
    public final void j0(int i) {
    }

    @Override // xz1
    public final void l1(int i) {
    }

    @Override // xz1
    public final void m(float f) {
    }

    @Override // xz1
    public final void n(boolean z) {
    }

    @Override // xz1
    public final void n1(boolean z) {
    }

    @Override // xz1
    public final void x(float f, int i) {
    }

    @Override // xz1
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // xz1
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // xz1
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
