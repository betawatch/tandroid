// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g15 implements i02 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ j15 b;

    public g15(j15 j15Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = j15Var;
        this.a = tL_starGiftUnique;
    }

    @Override // i02
    public final int E0() {
        return 0;
    }

    @Override // i02
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // i02
    public final zv1 I() {
        return null;
    }

    @Override // i02
    public final boolean L0(long j) {
        return false;
    }

    @Override // i02
    public final boolean Q0() {
        return false;
    }

    @Override // i02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // i02
    public final boolean V0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        j15 j15Var = this.b;
        io ioVar = j15Var.r1;
        j15Var.h1.a(this.a, njc.h(j15Var.a).e(), j15Var.n1.getTextWithEntities(), kh6.M0(2131749674, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        j15Var.v1 = codePointCount;
        int i2 = j15Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            ioVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new cx4((Object) this, (byte) 3));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        ioVar.c(kh6.E(i, ','), ioVar.getVisibility() == 0, true);
        if (ioVar.getVisibility() != 0) {
            ioVar.setVisibility(0);
            ioVar.setAlpha(0.0f);
            ioVar.setScaleX(0.5f);
            ioVar.setScaleY(0.5f);
        }
        ioVar.animate().setListener(null).cancel();
        ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            lxb.U(ioVar, nwb.p7, j15Var.H0);
        } else {
            lxb.U(ioVar, nwb.y6, j15Var.H0);
        }
    }

    @Override // i02
    public final boolean a0() {
        return true;
    }

    @Override // i02
    public final boolean e() {
        return false;
    }

    @Override // i02
    public final void f1(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // i02
    public final boolean g1() {
        return false;
    }

    @Override // i02
    public final int i() {
        return 0;
    }

    @Override // i02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // i02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // i02
    public final void A() {
    }

    @Override // i02
    public final void A0(int i) {
    }

    @Override // i02
    public final void B(boolean z) {
    }

    @Override // i02
    public final void D1() {
    }

    @Override // i02
    public final void F1(int i) {
    }

    @Override // i02
    public final void H() {
    }

    @Override // i02
    public final void I1() {
    }

    @Override // i02
    public final void K() {
    }

    @Override // i02
    public final void P1(boolean z) {
    }

    @Override // i02
    public final void R1() {
    }

    @Override // i02
    public final void U0() {
    }

    @Override // i02
    public final void Y0() {
    }

    @Override // i02
    public final void Y1() {
    }

    @Override // i02
    public final void Z0() {
    }

    @Override // i02
    public final void a2() {
    }

    @Override // i02
    public final void b1() {
    }

    @Override // i02
    public final void c() {
    }

    @Override // i02
    public final void d() {
    }

    @Override // i02
    public final void i0() {
    }

    @Override // i02
    public final void k1() {
    }

    @Override // i02
    public final void l() {
    }

    @Override // i02
    public final void m0() {
    }

    @Override // i02
    public final void n(float f) {
    }

    @Override // i02
    public final void o(boolean z) {
    }

    @Override // i02
    public final void p() {
    }

    @Override // i02
    public final void s() {
    }

    @Override // i02
    public final void s1() {
    }

    @Override // i02
    public final void x0() {
    }

    @Override // i02
    public final void x(float f, int i) {
    }

    @Override // i02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // i02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // i02
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
