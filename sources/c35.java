// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c35 implements yz1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ f35 b;

    public c35(f35 f35Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = f35Var;
        this.a = tL_starGiftUnique;
    }

    @Override // yz1
    public final pv1 D() {
        return null;
    }

    @Override // yz1
    public final void F0(CharSequence charSequence) {
        c(charSequence);
    }

    @Override // yz1
    public final boolean I0() {
        return false;
    }

    @Override // yz1
    public final boolean M() {
        return true;
    }

    public final void c(CharSequence charSequence) {
        int i;
        f35 f35Var = this.b;
        vo voVar = f35Var.v1;
        f35Var.k1.a(this.a, b6f.h(f35Var.a).e(), f35Var.r1.getTextWithEntities(), ki6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        f35Var.z1 = codePointCount;
        int i2 = f35Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            voVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ti4((Object) this, (byte) 7));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        voVar.c(ki6.E(i, ','), voVar.getVisibility() == 0, true);
        if (voVar.getVisibility() != 0) {
            voVar.setVisibility(0);
            voVar.setAlpha(0.0f);
            voVar.setScaleX(0.5f);
            voVar.setScaleY(0.5f);
        }
        voVar.animate().setListener(null).cancel();
        voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            cke.U(voVar, aje.j7, f35Var.K0);
        } else {
            cke.U(voVar, aje.s6, f35Var.K0);
        }
    }

    @Override // yz1
    public final boolean d() {
        return false;
    }

    @Override // yz1
    public final int f() {
        return 0;
    }

    @Override // yz1
    public final cic g() {
        return null;
    }

    @Override // yz1
    public final int g0() {
        return 0;
    }

    @Override // yz1
    public final TL_stories.StoryItem j0() {
        return null;
    }

    @Override // yz1
    public final boolean l0(long j) {
        return false;
    }

    @Override // yz1
    public final boolean o0() {
        return false;
    }

    @Override // yz1
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        c(charSequence);
    }

    @Override // yz1
    public final o6d q() {
        return null;
    }

    @Override // yz1
    public final boolean u0() {
        return false;
    }

    @Override // yz1
    public final void A0() {
    }

    @Override // yz1
    public final void B() {
    }

    @Override // yz1
    public final void B0() {
    }

    @Override // yz1
    public final void G() {
    }

    @Override // yz1
    public final void J0() {
    }

    @Override // yz1
    public final void K0() {
    }

    @Override // yz1
    public final void N0() {
    }

    @Override // yz1
    public final void Q0() {
    }

    @Override // yz1
    public final void S() {
    }

    @Override // yz1
    public final void U() {
    }

    @Override // yz1
    public final void V() {
    }

    @Override // yz1
    public final void a() {
    }

    @Override // yz1
    public final void b() {
    }

    @Override // yz1
    public final void h() {
    }

    @Override // yz1
    public final void l() {
    }

    @Override // yz1
    public final void l1() {
    }

    @Override // yz1
    public final void m() {
    }

    @Override // yz1
    public final void q0() {
    }

    @Override // yz1
    public final void r1() {
    }

    @Override // yz1
    public final void u1() {
    }

    @Override // yz1
    public final void x() {
    }

    @Override // yz1
    public final void z0() {
    }

    @Override // yz1
    public final void O0(int i) {
    }

    @Override // yz1
    public final void R0(boolean z) {
    }

    @Override // yz1
    public final void a0(int i) {
    }

    @Override // yz1
    public final void i(float f) {
    }

    @Override // yz1
    public final void k(boolean z) {
    }

    @Override // yz1
    public final void y(boolean z) {
    }

    @Override // yz1
    public final void v(float f, int i) {
    }

    @Override // yz1
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // yz1
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // yz1
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
