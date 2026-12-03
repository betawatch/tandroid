// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oz4 implements a02 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ rz4 b;

    public oz4(rz4 rz4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = rz4Var;
        this.a = tL_starGiftUnique;
    }

    @Override // a02
    public final int D0() {
        return 0;
    }

    @Override // a02
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // a02
    public final boolean F0(long j) {
        return false;
    }

    @Override // a02
    public final boolean H0() {
        return false;
    }

    @Override // a02
    public final rv1 J() {
        return null;
    }

    @Override // a02
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // a02
    public final boolean S0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        rz4 rz4Var = this.b;
        vn vnVar = rz4Var.r1;
        rz4Var.h1.a(this.a, ygc.h(rz4Var.a).e(), rz4Var.n1.getTextWithEntities(), qf6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        rz4Var.v1 = codePointCount;
        int i2 = rz4Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            vnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fi2(this, (byte) 27));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        vnVar.c(qf6.E(i, ','), vnVar.getVisibility() == 0, true);
        if (vnVar.getVisibility() != 0) {
            vnVar.setVisibility(0);
            vnVar.setAlpha(0.0f);
            vnVar.setScaleX(0.5f);
            vnVar.setScaleY(0.5f);
        }
        vnVar.animate().setListener(null).cancel();
        vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            uub.U(vnVar, wtb.p7, rz4Var.H0);
        } else {
            uub.U(vnVar, wtb.y6, rz4Var.H0);
        }
    }

    @Override // a02
    public final boolean b0() {
        return true;
    }

    @Override // a02
    public final void c1(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // a02
    public final boolean d1() {
        return false;
    }

    @Override // a02
    public final boolean f() {
        return false;
    }

    @Override // a02
    public final int j() {
        return 0;
    }

    @Override // a02
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // a02
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // a02
    public final void B() {
    }

    @Override // a02
    public final void B1() {
    }

    @Override // a02
    public final void C(boolean z) {
    }

    @Override // a02
    public final void C1(int i) {
    }

    @Override // a02
    public final void D1() {
    }

    @Override // a02
    public final void E1(boolean z) {
    }

    @Override // a02
    public final void I() {
    }

    @Override // a02
    public final void O1() {
    }

    @Override // a02
    public final void P1() {
    }

    @Override // a02
    public final void R() {
    }

    @Override // a02
    public final void R0() {
    }

    @Override // a02
    public final void S1() {
    }

    @Override // a02
    public final void V0() {
    }

    @Override // a02
    public final void W0() {
    }

    @Override // a02
    public final void Y0() {
    }

    @Override // a02
    public final void a() {
    }

    @Override // a02
    public final void e() {
    }

    @Override // a02
    public final void e0() {
    }

    @Override // a02
    public final void e1() {
    }

    @Override // a02
    public final void f0() {
    }

    @Override // a02
    public final void m() {
    }

    @Override // a02
    public final void n(float f) {
    }

    @Override // a02
    public final void o(boolean z) {
    }

    @Override // a02
    public final void o1() {
    }

    @Override // a02
    public final void p0() {
    }

    @Override // a02
    public final void q() {
    }

    @Override // a02
    public final void t() {
    }

    @Override // a02
    public final void z0(int i) {
    }

    @Override // a02
    public final void y(float f, int i) {
    }

    @Override // a02
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // a02
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // a02
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
