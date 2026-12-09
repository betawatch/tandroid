// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kk3 implements i02, xjb {
    public final /* synthetic */ bm3 a;

    public /* synthetic */ kk3(bm3 bm3Var) {
        this.a = bm3Var;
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
        bm3 bm3Var = this.a;
        bm.g3(new lj3(bm3Var, (byte) 18), 100L);
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            if (z) {
                if (vmaVar.h) {
                    vmaVar.e(charSequence, true);
                }
            } else {
                gg3 gg3Var = bm3Var.J2;
                if (gg3Var != null) {
                    bm.r(gg3Var);
                }
                gg3 gg3Var2 = new gg3(this, charSequence, (byte) 4);
                bm3Var.J2 = gg3Var2;
                bm.g3(gg3Var2, 1000L);
            }
        }
    }

    @Override // i02
    public final boolean V0() {
        return false;
    }

    @Override // xjb
    public final bkb a(long j) {
        qk3 qk3Var = this.a.F0;
        return bkb.c(qk3Var != null ? qk3Var.e(j) : null);
    }

    @Override // i02
    public final boolean a0() {
        return true;
    }

    @Override // xjb
    public final void b(long j, zya zyaVar) {
        bm3 bm3Var = this.a;
        if (bm3Var.F0 == null) {
            zyaVar.run();
            return;
        }
        bm3Var.R4(false, true);
        bm3Var.R = true;
        bm3Var.fragmentView.invalidate();
        if (j == 0 || j == bm3Var.getUserConfig().e()) {
            bm3Var.F0.T.g1(0, 0);
        } else {
            bm3Var.F0.k(j);
        }
        bm3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, zyaVar, (byte) 2));
    }

    @Override // i02
    public final boolean e() {
        return false;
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
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        bm3 bm3Var = this.a;
        ArrayList arrayList = bm3Var.K2;
        if (bm3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ll7.a(((Long) bm3Var.K2.get(i3)).longValue(), 0L));
        }
        bm3Var.E2.r(bm3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void f1(CharSequence charSequence) {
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
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
