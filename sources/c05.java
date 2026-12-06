// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c05 implements e02 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ f05 b;

    public c05(f05 f05Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = f05Var;
        this.a = tL_starGiftUnique;
    }

    @Override // e02
    public final vv1 D() {
        return null;
    }

    @Override // e02
    public final int I0() {
        return 0;
    }

    @Override // e02
    public final TL_stories.StoryItem K0() {
        return null;
    }

    @Override // e02
    public final boolean L0(long j) {
        return false;
    }

    @Override // e02
    public final boolean Q0() {
        return false;
    }

    @Override // e02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // e02
    public final boolean V0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        f05 f05Var = this.b;
        ao aoVar = f05Var.r1;
        f05Var.h1.a(this.a, uic.h(f05Var.a).e(), f05Var.n1.getTextWithEntities(), fg6.M0(2131749683, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        f05Var.v1 = codePointCount;
        int i2 = f05Var.u1;
        byte b = 1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            aoVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xw4(this, b));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        aoVar.c(fg6.E(i, ','), aoVar.getVisibility() == 0, true);
        if (aoVar.getVisibility() != 0) {
            aoVar.setVisibility(0);
            aoVar.setAlpha(0.0f);
            aoVar.setScaleX(0.5f);
            aoVar.setScaleY(0.5f);
        }
        aoVar.animate().setListener(null).cancel();
        aoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            qwb.U(aoVar, svb.p7, f05Var.H0);
        } else {
            qwb.U(aoVar, svb.y6, f05Var.H0);
        }
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final boolean e0() {
        return true;
    }

    @Override // e02
    public final void f1(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // e02
    public final boolean g1() {
        return false;
    }

    @Override // e02
    public final int i() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void C0(int i) {
    }

    @Override // e02
    public final void G1() {
    }

    @Override // e02
    public final void N1(int i) {
    }

    @Override // e02
    public final void O1() {
    }

    @Override // e02
    public final void P1(boolean z) {
    }

    @Override // e02
    public final void Q() {
    }

    @Override // e02
    public final void U0() {
    }

    @Override // e02
    public final void W1() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void Y1() {
    }

    @Override // e02
    public final void Z0() {
    }

    @Override // e02
    public final void b1() {
    }

    @Override // e02
    public final void b2() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // e02
    public final void k1() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void n(float f) {
    }

    @Override // e02
    public final void o(boolean z) {
    }

    @Override // e02
    public final void o0() {
    }

    @Override // e02
    public final void p() {
    }

    @Override // e02
    public final void s() {
    }

    @Override // e02
    public final void s1() {
    }

    @Override // e02
    public final void y() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // e02
    public final void x(float f, int i) {
    }

    @Override // e02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // e02
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
