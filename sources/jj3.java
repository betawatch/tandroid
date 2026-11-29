// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jj3 implements xz1, jeb {
    public final /* synthetic */ bl3 a;

    public /* synthetic */ jj3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    @Override // xz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // xz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // xz1
    public final boolean H0() {
        return false;
    }

    @Override // xz1
    public final ov1 J() {
        return null;
    }

    @Override // xz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        bl3 bl3Var = this.a;
        hm.d3(new ki3(bl3Var, (byte) 18), 100L);
        mha mhaVar = bl3Var.I2;
        if (mhaVar != null) {
            if (z) {
                if (mhaVar.h) {
                    mhaVar.e(charSequence, true);
                }
            } else {
                ye3 ye3Var = bl3Var.J2;
                if (ye3Var != null) {
                    hm.r(ye3Var);
                }
                ye3 ye3Var2 = new ye3(this, charSequence, (byte) 5);
                bl3Var.J2 = ye3Var2;
                hm.d3(ye3Var2, 1000L);
            }
        }
    }

    @Override // xz1
    public final boolean S0() {
        return false;
    }

    @Override // xz1
    public final boolean V() {
        return true;
    }

    @Override // jeb
    public final neb b(long j) {
        pj3 pj3Var = this.a.F0;
        return neb.c(pj3Var != null ? pj3Var.e(j) : null);
    }

    @Override // jeb
    public final void c(long j, kta ktaVar) {
        bl3 bl3Var = this.a;
        if (bl3Var.F0 == null) {
            ktaVar.run();
            return;
        }
        bl3Var.R4(false, true);
        bl3Var.R = true;
        bl3Var.fragmentView.invalidate();
        if (j == 0 || j == bl3Var.getUserConfig().e()) {
            bl3Var.F0.T.g1(0, 0);
        } else {
            bl3Var.F0.k(j);
        }
        bl3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, ktaVar, (byte) 2));
    }

    @Override // xz1
    public final boolean d1() {
        return false;
    }

    @Override // xz1
    public final boolean g() {
        return false;
    }

    @Override // xz1
    public final int j() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // xz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        bl3 bl3Var = this.a;
        ArrayList arrayList = bl3Var.K2;
        if (bl3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(mh7.a(((Long) bl3Var.K2.get(i3)).longValue(), 0L));
        }
        bl3Var.E2.q(bl3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // xz1
    public final int z0() {
        return 0;
    }

    @Override // xz1
    public final void B() {
    }

    @Override // xz1
    public final void B1() {
    }

    @Override // xz1
    public final void D1() {
    }

    @Override // xz1
    public final void I() {
    }

    @Override // xz1
    public final void O1() {
    }

    @Override // xz1
    public final void P1() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void R0() {
    }

    @Override // xz1
    public final void S1() {
    }

    @Override // xz1
    public final void V0() {
    }

    @Override // xz1
    public final void W0() {
    }

    @Override // xz1
    public final void Y0() {
    }

    @Override // xz1
    public final void a() {
    }

    @Override // xz1
    public final void e() {
    }

    @Override // xz1
    public final void e0() {
    }

    @Override // xz1
    public final void e1() {
    }

    @Override // xz1
    public final void f0() {
    }

    @Override // xz1
    public final void m0() {
    }

    @Override // xz1
    public final void n() {
    }

    @Override // xz1
    public final void o1() {
    }

    @Override // xz1
    public final void r() {
    }

    @Override // xz1
    public final void v() {
    }

    @Override // xz1
    public final void C(boolean z) {
    }

    @Override // xz1
    public final void C1(int i) {
    }

    @Override // xz1
    public final void E1(boolean z) {
    }

    @Override // xz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // xz1
    public final void o(float f) {
    }

    @Override // xz1
    public final void p(boolean z) {
    }

    @Override // xz1
    public final void v0(int i) {
    }

    @Override // xz1
    public final void y(float f, int i) {
    }

    @Override // xz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // xz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
