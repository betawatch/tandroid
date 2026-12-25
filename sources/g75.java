// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g75 implements y12 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ j75 b;

    public g75(j75 j75Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = j75Var;
        this.a = tL_starGiftUnique;
    }

    @Override // y12
    public final boolean A0() {
        return false;
    }

    @Override // y12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // y12
    public final boolean E0() {
        return false;
    }

    @Override // y12
    public final lx1 K() {
        return null;
    }

    @Override // y12
    public final void V0(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // y12
    public final boolean X0() {
        return false;
    }

    @Override // y12
    public final boolean Z() {
        return true;
    }

    public final void b(CharSequence charSequence) {
        int i;
        j75 j75Var = this.b;
        kp kpVar = j75Var.v1;
        j75Var.k1.a(this.a, yuc.h(j75Var.a).e(), j75Var.r1.getTextWithEntities(), uo6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        j75Var.z1 = codePointCount;
        int i2 = j75Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            kpVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qo4((Object) this, (byte) 6));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        kpVar.c(uo6.E(i, ','), kpVar.getVisibility() == 0, true);
        if (kpVar.getVisibility() != 0) {
            kpVar.setVisibility(0);
            kpVar.setAlpha(0.0f);
            kpVar.setScaleX(0.5f);
            kpVar.setScaleY(0.5f);
        }
        kpVar.animate().setListener(null).cancel();
        kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            f8c.U(kpVar, d7c.j7, j75Var.K0);
        } else {
            f8c.U(kpVar, d7c.s6, j75Var.K0);
        }
    }

    @Override // y12
    public final boolean d() {
        return false;
    }

    @Override // y12
    public final int e() {
        return 0;
    }

    @Override // y12
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // y12
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override // y12
    public final int v0() {
        return 0;
    }

    @Override // y12
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override // y12
    public final boolean y0(long j) {
        return false;
    }

    @Override // y12
    public final void A1() {
    }

    @Override // y12
    public final void C() {
    }

    @Override // y12
    public final void D0() {
    }

    @Override // y12
    public final void G0() {
    }

    @Override // y12
    public final void I0() {
    }

    @Override // y12
    public final void J0() {
    }

    @Override // y12
    public final void M() {
    }

    @Override // y12
    public final void Z0() {
    }

    @Override // y12
    public final void a() {
    }

    @Override // y12
    public final void c() {
    }

    @Override // y12
    public final void e0() {
    }

    @Override // y12
    public final void g0() {
    }

    @Override // y12
    public final void h() {
    }

    @Override // y12
    public final void h1() {
    }

    @Override // y12
    public final void j0() {
    }

    @Override // y12
    public final void k1() {
    }

    @Override // y12
    public final void m() {
    }

    @Override // y12
    public final void m1() {
    }

    @Override // y12
    public final void n() {
    }

    @Override // y12
    public final void w() {
    }

    @Override // y12
    public final void y1() {
    }

    @Override // y12
    public final void z1() {
    }

    @Override // y12
    public final void i(float f) {
    }

    @Override // y12
    public final void l(boolean z) {
    }

    @Override // y12
    public final void l1(int i) {
    }

    @Override // y12
    public final void u0(int i) {
    }

    @Override // y12
    public final void u1(boolean z) {
    }

    @Override // y12
    public final void x(boolean z) {
    }

    @Override // y12
    public final void t(float f, int i) {
    }

    @Override // y12
    public final void M0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // y12
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // y12
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
