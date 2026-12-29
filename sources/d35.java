// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d35 implements zz1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ g35 b;

    public d35(g35 g35Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = g35Var;
        this.a = tL_starGiftUnique;
    }

    @Override // zz1
    public final pv1 D() {
        return null;
    }

    @Override // zz1
    public final void I0(CharSequence charSequence) {
        c(charSequence);
    }

    @Override // zz1
    public final boolean J0() {
        return false;
    }

    @Override // zz1
    public final boolean M() {
        return true;
    }

    public final void c(CharSequence charSequence) {
        int i;
        g35 g35Var = this.b;
        vo voVar = g35Var.v1;
        g35Var.k1.a(this.a, t9f.h(g35Var.a).e(), g35Var.r1.getTextWithEntities(), fj6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        g35Var.z1 = codePointCount;
        int i2 = g35Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            voVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ui4((Object) this, (byte) 7));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        voVar.c(fj6.E(i, ','), voVar.getVisibility() == 0, true);
        if (voVar.getVisibility() != 0) {
            voVar.setVisibility(0);
            voVar.setAlpha(0.0f);
            voVar.setScaleX(0.5f);
            voVar.setScaleY(0.5f);
        }
        voVar.animate().setListener(null).cancel();
        voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            ane.U(voVar, yle.j7, g35Var.K0);
        } else {
            ane.U(voVar, yle.s6, g35Var.K0);
        }
    }

    @Override // zz1
    public final boolean d() {
        return false;
    }

    @Override // zz1
    public final int f() {
        return 0;
    }

    @Override // zz1
    public final ukc g() {
        return null;
    }

    @Override // zz1
    public final int i0() {
        return 0;
    }

    @Override // zz1
    public final TL_stories.StoryItem k0() {
        return null;
    }

    @Override // zz1
    public final boolean m0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean n0() {
        return false;
    }

    @Override // zz1
    public final void o0(CharSequence charSequence, boolean z, boolean z2) {
        c(charSequence);
    }

    @Override // zz1
    public final i9d q() {
        return null;
    }

    @Override // zz1
    public final boolean t0() {
        return false;
    }

    @Override // zz1
    public final void A0() {
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void B0() {
    }

    @Override // zz1
    public final void D0() {
    }

    @Override // zz1
    public final void G() {
    }

    @Override // zz1
    public final void K0() {
    }

    @Override // zz1
    public final void L0() {
    }

    @Override // zz1
    public final void O0() {
    }

    @Override // zz1
    public final void R0() {
    }

    @Override // zz1
    public final void T() {
    }

    @Override // zz1
    public final void U() {
    }

    @Override // zz1
    public final void V() {
    }

    @Override // zz1
    public final void a() {
    }

    @Override // zz1
    public final void b() {
    }

    @Override // zz1
    public final void h() {
    }

    @Override // zz1
    public final void l() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q1() {
    }

    @Override // zz1
    public final void u1() {
    }

    @Override // zz1
    public final void v1() {
    }

    @Override // zz1
    public final void x() {
    }

    @Override // zz1
    public final void Q0(int i) {
    }

    @Override // zz1
    public final void X0(boolean z) {
    }

    @Override // zz1
    public final void f0(int i) {
    }

    @Override // zz1
    public final void i(float f) {
    }

    @Override // zz1
    public final void k(boolean z) {
    }

    @Override // zz1
    public final void y(boolean z) {
    }

    @Override // zz1
    public final void v(float f, int i) {
    }

    @Override // zz1
    public final void E0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zz1
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // zz1
    public final void i1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
