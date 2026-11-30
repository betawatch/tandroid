// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bx4 implements az1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ ex4 b;

    public bx4(ex4 ex4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = ex4Var;
        this.a = tL_starGiftUnique;
    }

    @Override // az1
    public final int E0() {
        return 0;
    }

    @Override // az1
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // az1
    public final boolean H0(long j) {
        return false;
    }

    @Override // az1
    public final boolean L0() {
        return false;
    }

    @Override // az1
    public final ru1 R() {
        return null;
    }

    @Override // az1
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        ex4 ex4Var = this.b;
        hn hnVar = ex4Var.v1;
        ex4Var.l1.a(this.a, pdc.h(ex4Var.a).e(), ex4Var.r1.getTextWithEntities(), sc6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        ex4Var.z1 = codePointCount;
        int i2 = ex4Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            hnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ln2(this, (byte) 25));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        hnVar.c(sc6.E(i, ','), hnVar.getVisibility() == 0, true);
        if (hnVar.getVisibility() != 0) {
            hnVar.setVisibility(0);
            hnVar.setAlpha(0.0f);
            hnVar.setScaleX(0.5f);
            hnVar.setScaleY(0.5f);
        }
        hnVar.animate().setListener(null).cancel();
        hnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            nrb.U(hnVar, pqb.p7, ex4Var.J0);
        } else {
            nrb.U(hnVar, pqb.y6, ex4Var.J0);
        }
    }

    @Override // az1
    public final void d1(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // az1
    public final boolean e0() {
        return true;
    }

    @Override // az1
    public final boolean e1() {
        return false;
    }

    @Override // az1
    public final boolean g() {
        return false;
    }

    @Override // az1
    public final int j() {
        return 0;
    }

    @Override // az1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // az1
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override // az1
    public final void B1() {
    }

    @Override // az1
    public final void C() {
    }

    @Override // az1
    public final void D1() {
    }

    @Override // az1
    public final void J() {
    }

    @Override // az1
    public final void O1() {
    }

    @Override // az1
    public final void P1() {
    }

    @Override // az1
    public final void S0() {
    }

    @Override // az1
    public final void S1() {
    }

    @Override // az1
    public final void V() {
    }

    @Override // az1
    public final void W0() {
    }

    @Override // az1
    public final void X0() {
    }

    @Override // az1
    public final void Z0() {
    }

    @Override // az1
    public final void a() {
    }

    @Override // az1
    public final void e() {
    }

    @Override // az1
    public final void f0() {
    }

    @Override // az1
    public final void g1() {
    }

    @Override // az1
    public final void i0() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void p1() {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void t0() {
    }

    @Override // az1
    public final void w() {
    }

    @Override // az1
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void E1(boolean z) {
    }

    @Override // az1
    public final void o(float f) {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // az1
    public final void z0(int i) {
    }

    @Override // az1
    public final void B(float f, int i) {
    }

    @Override // az1
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // az1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
