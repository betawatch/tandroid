// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a25 implements e02 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ d25 b;

    public a25(d25 d25Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = d25Var;
        this.a = tL_starGiftUnique;
    }

    @Override // e02
    public final vv1 A() {
        return null;
    }

    @Override // e02
    public final boolean E0() {
        return false;
    }

    @Override // e02
    public final boolean I() {
        return true;
    }

    @Override // e02
    public final void T0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // e02
    public final boolean U0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        d25 d25Var = this.b;
        jo joVar = d25Var.r1;
        d25Var.h1.a(this.a, ilc.h(d25Var.a).e(), d25Var.n1.getTextWithEntities(), ki6.M0(2131749660, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        d25Var.v1 = codePointCount;
        int i2 = d25Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sx4((Object) this, (byte) 3));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        joVar.c(ki6.E(i, ','), joVar.getVisibility() == 0, true);
        if (joVar.getVisibility() != 0) {
            joVar.setVisibility(0);
            joVar.setAlpha(0.0f);
            joVar.setScaleX(0.5f);
            joVar.setScaleY(0.5f);
        }
        joVar.animate().setListener(null).cancel();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            izb.U(joVar, gyb.j7, d25Var.H0);
        } else {
            izb.U(joVar, gyb.s6, d25Var.H0);
        }
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final int f() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // e02
    public final int p0() {
        return 0;
    }

    @Override // e02
    public final TL_stories.StoryItem q0() {
        return null;
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers s() {
        return null;
    }

    @Override // e02
    public final boolean s0(long j) {
        return false;
    }

    @Override // e02
    public final boolean v0() {
        return false;
    }

    @Override // e02
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // e02
    public final void B0() {
    }

    @Override // e02
    public final void C1() {
    }

    @Override // e02
    public final void F() {
    }

    @Override // e02
    public final void L() {
    }

    @Override // e02
    public final void L0() {
    }

    @Override // e02
    public final void O0() {
    }

    @Override // e02
    public final void P0() {
    }

    @Override // e02
    public final void S() {
    }

    @Override // e02
    public final void V() {
    }

    @Override // e02
    public final void V0() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void h() {
    }

    @Override // e02
    public final void i1() {
    }

    @Override // e02
    public final void j(float f) {
    }

    @Override // e02
    public final void k(boolean z) {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void l1(int i) {
    }

    @Override // e02
    public final void m0(int i) {
    }

    @Override // e02
    public final void m1() {
    }

    @Override // e02
    public final void o() {
    }

    @Override // e02
    public final void q1(boolean z) {
    }

    @Override // e02
    public final void u1() {
    }

    @Override // e02
    public final void w() {
    }

    @Override // e02
    public final void x1() {
    }

    @Override // e02
    public final void y(boolean z) {
    }

    @Override // e02
    public final void z() {
    }

    @Override // e02
    public final void v(float f, int i) {
    }

    @Override // e02
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // e02
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
