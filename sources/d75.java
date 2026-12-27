// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d75 implements t12 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ g75 b;

    public d75(g75 g75Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = g75Var;
        this.a = tL_starGiftUnique;
    }

    @Override // t12
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // t12
    public final gx1 D() {
        return null;
    }

    @Override // t12
    public final boolean E0() {
        return false;
    }

    @Override // t12
    public final void K0(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // t12
    public final boolean N() {
        return true;
    }

    @Override // t12
    public final boolean V0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        g75 g75Var = this.b;
        ip ipVar = g75Var.v1;
        g75Var.k1.a(this.a, mfe.h(g75Var.a).e(), g75Var.r1.getTextWithEntities(), qo6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        g75Var.z1 = codePointCount;
        int i2 = g75Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            ipVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new jo4((Object) this, (byte) 6));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        ipVar.c(qo6.E(i, ','), ipVar.getVisibility() == 0, true);
        if (ipVar.getVisibility() != 0) {
            ipVar.setVisibility(0);
            ipVar.setAlpha(0.0f);
            ipVar.setScaleX(0.5f);
            ipVar.setScaleY(0.5f);
        }
        ipVar.animate().setListener(null).cancel();
        ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            qsd.U(ipVar, ord.j7, g75Var.K0);
        } else {
            qsd.U(ipVar, ord.s6, g75Var.K0);
        }
    }

    @Override // t12
    public final boolean d() {
        return false;
    }

    @Override // t12
    public final int e() {
        return 0;
    }

    @Override // t12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // t12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // t12
    public final int s0() {
        return 0;
    }

    @Override // t12
    public final TL_stories.StoryItem w0() {
        return null;
    }

    @Override // t12
    public final boolean x0(long j) {
        return false;
    }

    @Override // t12
    public final boolean z0() {
        return false;
    }

    @Override // t12
    public final void C0() {
    }

    @Override // t12
    public final void F0() {
    }

    @Override // t12
    public final void G0() {
    }

    @Override // t12
    public final void H0() {
    }

    @Override // t12
    public final void I() {
    }

    @Override // t12
    public final void S() {
    }

    @Override // t12
    public final void X0() {
    }

    @Override // t12
    public final void Y() {
    }

    @Override // t12
    public final void a() {
    }

    @Override // t12
    public final void a1() {
    }

    @Override // t12
    public final void c() {
    }

    @Override // t12
    public final void c0() {
    }

    @Override // t12
    public final void d1() {
    }

    @Override // t12
    public final void g() {
    }

    @Override // t12
    public final void l() {
    }

    @Override // t12
    public final void m() {
    }

    @Override // t12
    public final void n1() {
    }

    @Override // t12
    public final void q1() {
    }

    @Override // t12
    public final void t1() {
    }

    @Override // t12
    public final void v() {
    }

    @Override // t12
    public final void z() {
    }

    @Override // t12
    public final void z1() {
    }

    @Override // t12
    public final void e1(int i) {
    }

    @Override // t12
    public final void h(float f) {
    }

    @Override // t12
    public final void k(boolean z) {
    }

    @Override // t12
    public final void m0(int i) {
    }

    @Override // t12
    public final void o1(boolean z) {
    }

    @Override // t12
    public final void x(boolean z) {
    }

    @Override // t12
    public final void s(float f, int i) {
    }

    @Override // t12
    public final void J0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // t12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // t12
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
