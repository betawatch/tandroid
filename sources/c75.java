// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c75 implements s12 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ f75 b;

    public c75(f75 f75Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = f75Var;
        this.a = tL_starGiftUnique;
    }

    @Override // s12
    public final fx1 D() {
        return null;
    }

    @Override // s12
    public final boolean D0() {
        return false;
    }

    @Override // s12
    public final void J0(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // s12
    public final boolean N() {
        return true;
    }

    @Override // s12
    public final boolean U0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        f75 f75Var = this.b;
        ip ipVar = f75Var.v1;
        f75Var.k1.a(this.a, aee.h(f75Var.a).e(), f75Var.r1.getTextWithEntities(), oo6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        f75Var.z1 = codePointCount;
        int i2 = f75Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            ipVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new io4((Object) this, (byte) 6));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        ipVar.c(oo6.E(i, ','), ipVar.getVisibility() == 0, true);
        if (ipVar.getVisibility() != 0) {
            ipVar.setVisibility(0);
            ipVar.setAlpha(0.0f);
            ipVar.setScaleX(0.5f);
            ipVar.setScaleY(0.5f);
        }
        ipVar.animate().setListener(null).cancel();
        ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            hrd.U(ipVar, fqd.j7, f75Var.K0);
        } else {
            hrd.U(ipVar, fqd.s6, f75Var.K0);
        }
    }

    @Override // s12
    public final boolean d() {
        return false;
    }

    @Override // s12
    public final int e() {
        return 0;
    }

    @Override // s12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // s12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // s12
    public final int r0() {
        return 0;
    }

    @Override // s12
    public final TL_stories.StoryItem v0() {
        return null;
    }

    @Override // s12
    public final boolean w0(long j) {
        return false;
    }

    @Override // s12
    public final boolean y0() {
        return false;
    }

    @Override // s12
    public final void z0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // s12
    public final void B0() {
    }

    @Override // s12
    public final void E0() {
    }

    @Override // s12
    public final void F0() {
    }

    @Override // s12
    public final void G0() {
    }

    @Override // s12
    public final void I() {
    }

    @Override // s12
    public final void S() {
    }

    @Override // s12
    public final void W0() {
    }

    @Override // s12
    public final void X() {
    }

    @Override // s12
    public final void Z0() {
    }

    @Override // s12
    public final void a() {
    }

    @Override // s12
    public final void b0() {
    }

    @Override // s12
    public final void c() {
    }

    @Override // s12
    public final void c1() {
    }

    @Override // s12
    public final void g() {
    }

    @Override // s12
    public final void l() {
    }

    @Override // s12
    public final void m() {
    }

    @Override // s12
    public final void m1() {
    }

    @Override // s12
    public final void p1() {
    }

    @Override // s12
    public final void s1() {
    }

    @Override // s12
    public final void v() {
    }

    @Override // s12
    public final void y1() {
    }

    @Override // s12
    public final void z() {
    }

    @Override // s12
    public final void d1(int i) {
    }

    @Override // s12
    public final void h(float f) {
    }

    @Override // s12
    public final void k(boolean z) {
    }

    @Override // s12
    public final void l0(int i) {
    }

    @Override // s12
    public final void n1(boolean z) {
    }

    @Override // s12
    public final void x(boolean z) {
    }

    @Override // s12
    public final void s(float f, int i) {
    }

    @Override // s12
    public final void I0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // s12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // s12
    public final void o1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
