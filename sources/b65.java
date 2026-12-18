// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b65 implements c12 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ e65 b;

    public b65(e65 e65Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = e65Var;
        this.a = tL_starGiftUnique;
    }

    @Override // c12
    public final boolean A0() {
        return false;
    }

    @Override // c12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // c12
    public final ow1 F() {
        return null;
    }

    @Override // c12
    public final boolean F0() {
        return false;
    }

    @Override // c12
    public final boolean N() {
        return true;
    }

    @Override // c12
    public final void V0(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // c12
    public final boolean X0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        e65 e65Var = this.b;
        ko koVar = e65Var.u1;
        e65Var.k1.a(this.a, ztc.h(e65Var.a).e(), e65Var.q1.getTextWithEntities(), on6.M0(2131749636, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        e65Var.y1 = codePointCount;
        int i2 = e65Var.x1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            koVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new g15((Object) this, (byte) 4));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        koVar.c(on6.E(i, ','), koVar.getVisibility() == 0, true);
        if (koVar.getVisibility() != 0) {
            koVar.setVisibility(0);
            koVar.setAlpha(0.0f);
            koVar.setScaleX(0.5f);
            koVar.setScaleY(0.5f);
        }
        koVar.animate().setListener(null).cancel();
        koVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            m7c.U(koVar, j6c.j7, e65Var.K0);
        } else {
            m7c.U(koVar, j6c.s6, e65Var.K0);
        }
    }

    @Override // c12
    public final boolean d() {
        return false;
    }

    @Override // c12
    public final int e() {
        return 0;
    }

    @Override // c12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // c12
    public final TLRPC.TL_channels_sendAsPeers q() {
        return null;
    }

    @Override // c12
    public final int w0() {
        return 0;
    }

    @Override // c12
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override // c12
    public final boolean z0(long j) {
        return false;
    }

    @Override // c12
    public final void A1() {
    }

    @Override // c12
    public final void B1() {
    }

    @Override // c12
    public final void C() {
    }

    @Override // c12
    public final void E0() {
    }

    @Override // c12
    public final void G0() {
    }

    @Override // c12
    public final void J0() {
    }

    @Override // c12
    public final void K0() {
    }

    @Override // c12
    public final void M() {
    }

    @Override // c12
    public final void O() {
    }

    @Override // c12
    public final void Z0() {
    }

    @Override // c12
    public final void a() {
    }

    @Override // c12
    public final void b0() {
    }

    @Override // c12
    public final void c() {
    }

    @Override // c12
    public final void c1() {
    }

    @Override // c12
    public final void d1() {
    }

    @Override // c12
    public final void g() {
    }

    @Override // c12
    public final void i0() {
    }

    @Override // c12
    public final void l() {
    }

    @Override // c12
    public final void n() {
    }

    @Override // c12
    public final void n1() {
    }

    @Override // c12
    public final void w() {
    }

    @Override // c12
    public final void x1() {
    }

    @Override // c12
    public final void h(float f) {
    }

    @Override // c12
    public final void j(boolean z) {
    }

    @Override // c12
    public final void m1(int i) {
    }

    @Override // c12
    public final void o1(boolean z) {
    }

    @Override // c12
    public final void s0(int i) {
    }

    @Override // c12
    public final void x(boolean z) {
    }

    @Override // c12
    public final void s(float f, int i) {
    }

    @Override // c12
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // c12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // c12
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
