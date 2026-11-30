// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oi3 implements az1, hfb {
    public final /* synthetic */ gk3 a;

    public /* synthetic */ oi3(gk3 gk3Var) {
        this.a = gk3Var;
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
        gk3 gk3Var = this.a;
        hl.e3(new oh3(gk3Var, (byte) 18), 100L);
        lia liaVar = gk3Var.I2;
        if (liaVar != null) {
            if (z) {
                if (liaVar.h) {
                    liaVar.e(charSequence, true);
                }
            } else {
                ie3 ie3Var = gk3Var.J2;
                if (ie3Var != null) {
                    hl.r(ie3Var);
                }
                ie3 ie3Var2 = new ie3(this, charSequence, (byte) 4);
                gk3Var.J2 = ie3Var2;
                hl.e3(ie3Var2, 1000L);
            }
        }
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    @Override // hfb
    public final lfb b(long j) {
        ui3 ui3Var = this.a.F0;
        return lfb.c(ui3Var != null ? ui3Var.e(j) : null);
    }

    @Override // hfb
    public final void c(long j, jua juaVar) {
        gk3 gk3Var = this.a;
        if (gk3Var.F0 == null) {
            juaVar.run();
            return;
        }
        gk3Var.Q4(false, true);
        gk3Var.R = true;
        gk3Var.fragmentView.invalidate();
        if (j == 0 || j == gk3Var.getUserConfig().e()) {
            gk3Var.F0.T.g1(0, 0);
        } else {
            gk3Var.F0.k(j);
        }
        gk3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, juaVar, (byte) 2));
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
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        gk3 gk3Var = this.a;
        ArrayList arrayList = gk3Var.K2;
        if (gk3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(th7.a(((Long) gk3Var.K2.get(i3)).longValue(), 0L));
        }
        gk3Var.E2.q(gk3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void D1() {
    }

    @Override // az1
    public final void E1(boolean z) {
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
    public final void d1(CharSequence charSequence) {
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
    public final void m0() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void o(float f) {
    }

    @Override // az1
    public final void o1() {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void w() {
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
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
