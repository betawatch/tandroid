// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class no3 implements y12, lub {
    public final /* synthetic */ eq3 a;

    public /* synthetic */ no3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override // y12
    public final boolean A0() {
        return false;
    }

    @Override // y12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        eq3 eq3Var = this.a;
        cn.h3(new pn3(eq3Var, (byte) 18), 100L);
        swa swaVar = eq3Var.L2;
        if (swaVar != null) {
            if (z) {
                if (swaVar.h) {
                    swaVar.e(charSequence, true);
                }
            } else {
                bk3 bk3Var = eq3Var.M2;
                if (bk3Var != null) {
                    cn.r(bk3Var);
                }
                bk3 bk3Var2 = new bk3(this, charSequence, (byte) 5);
                eq3Var.M2 = bk3Var2;
                cn.h3(bk3Var2, 1000L);
            }
        }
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
    public final boolean X0() {
        return false;
    }

    @Override // y12
    public final boolean Z() {
        return true;
    }

    @Override // lub
    public final pub b(long j) {
        to3 to3Var = this.a.I0;
        return pub.c(to3Var != null ? to3Var.e(j) : null);
    }

    @Override // y12
    public final boolean d() {
        return false;
    }

    @Override // y12
    public final int e() {
        return 0;
    }

    @Override // lub
    public final void f(long j, t5a t5aVar) {
        eq3 eq3Var = this.a;
        if (eq3Var.I0 == null) {
            t5aVar.run();
            return;
        }
        eq3Var.Z4(false, true);
        eq3Var.U = true;
        eq3Var.fragmentView.invalidate();
        if (j == 0 || j == eq3Var.getUserConfig().e()) {
            eq3Var.I0.W.g1(0, 0);
        } else {
            eq3Var.I0.k(j);
        }
        eq3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, t5aVar, (byte) 2));
    }

    @Override // y12
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // y12
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        eq3 eq3Var = this.a;
        ArrayList arrayList = eq3Var.N2;
        if (eq3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ps7.a(((Long) eq3Var.N2.get(i3)).longValue(), 0L));
        }
        eq3Var.H2.t(eq3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void V0(CharSequence charSequence) {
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
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
