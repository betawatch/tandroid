// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g15 implements e02 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ j15 b;

    public g15(j15 j15Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = j15Var;
        this.a = tL_starGiftUnique;
    }

    @Override // e02
    public final int E0() {
        return 0;
    }

    @Override // e02
    public final wv1 I() {
        return null;
    }

    @Override // e02
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override // e02
    public final boolean M0(long j) {
        return false;
    }

    @Override // e02
    public final boolean R0() {
        return false;
    }

    @Override // e02
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // e02
    public final boolean W0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        j15 j15Var = this.b;
        io ioVar = j15Var.r1;
        j15Var.h1.a(this.a, djc.h(j15Var.a).e(), j15Var.n1.getTextWithEntities(), jh6.M0(2131749669, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        j15Var.v1 = codePointCount;
        int i2 = j15Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            ioVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ax4((Object) this, (byte) 3));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        ioVar.c(jh6.E(i, ','), ioVar.getVisibility() == 0, true);
        if (ioVar.getVisibility() != 0) {
            ioVar.setVisibility(0);
            ioVar.setAlpha(0.0f);
            ioVar.setScaleX(0.5f);
            ioVar.setScaleY(0.5f);
        }
        ioVar.animate().setListener(null).cancel();
        ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            hxb.U(ioVar, jwb.p7, j15Var.H0);
        } else {
            hxb.U(ioVar, jwb.y6, j15Var.H0);
        }
    }

    @Override // e02
    public final boolean a0() {
        return true;
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final void g1(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // e02
    public final boolean h1() {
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
    public final void A() {
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void D0(int i) {
    }

    @Override // e02
    public final void E1() {
    }

    @Override // e02
    public final void K() {
    }

    @Override // e02
    public final void O1(int i) {
    }

    @Override // e02
    public final void P1() {
    }

    @Override // e02
    public final void Q1(boolean z) {
    }

    @Override // e02
    public final void V0() {
    }

    @Override // e02
    public final void X1() {
    }

    @Override // e02
    public final void Z0() {
    }

    @Override // e02
    public final void Z1() {
    }

    @Override // e02
    public final void a1() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void c1() {
    }

    @Override // e02
    public final void c2() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void l1() {
    }

    @Override // e02
    public final void m(float f) {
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
    public final void t1() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // e02
    public final void x(float f, int i) {
    }

    @Override // e02
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // e02
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
