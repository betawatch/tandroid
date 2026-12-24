// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j75 implements a22 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ m75 b;

    public j75(m75 m75Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = m75Var;
        this.a = tL_starGiftUnique;
    }

    @Override // a22
    public final boolean B0() {
        return false;
    }

    @Override // a22
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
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
    public final void W0(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // a22
    public final boolean Y0() {
        return false;
    }

    @Override // a22
    public final boolean a0() {
        return true;
    }

    public final void b(CharSequence charSequence) {
        int i;
        m75 m75Var = this.b;
        kp kpVar = m75Var.u1;
        m75Var.k1.a(this.a, hwc.h(m75Var.a).e(), m75Var.q1.getTextWithEntities(), xo6.M0(2131749590, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        m75Var.y1 = codePointCount;
        int i2 = m75Var.x1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            kpVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new so4((Object) this, (byte) 6));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        kpVar.c(xo6.E(i, ','), kpVar.getVisibility() == 0, true);
        if (kpVar.getVisibility() != 0) {
            kpVar.setVisibility(0);
            kpVar.setAlpha(0.0f);
            kpVar.setScaleX(0.5f);
            kpVar.setScaleY(0.5f);
        }
        kpVar.animate().setListener(null).cancel();
        kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            n9c.U(kpVar, l8c.j7, m75Var.K0);
        } else {
            n9c.U(kpVar, l8c.s6, m75Var.K0);
        }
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
    public final void i1() {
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
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // a22
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // a22
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
