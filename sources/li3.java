// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class li3 implements az1, aeb {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ li3(dk3 dk3Var) {
        this.a = dk3Var;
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
        dk3 dk3Var = this.a;
        gl.e3(new lh3(dk3Var, (byte) 18), 100L);
        fha fhaVar = dk3Var.I2;
        if (fhaVar != null) {
            if (z) {
                if (fhaVar.h) {
                    fhaVar.e(charSequence, true);
                }
            } else {
                fe3 fe3Var = dk3Var.J2;
                if (fe3Var != null) {
                    gl.r(fe3Var);
                }
                fe3 fe3Var2 = new fe3(this, charSequence, (byte) 4);
                dk3Var.J2 = fe3Var2;
                gl.e3(fe3Var2, 1000L);
            }
        }
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    @Override // aeb
    public final eeb b(long j) {
        ri3 ri3Var = this.a.F0;
        return eeb.c(ri3Var != null ? ri3Var.e(j) : null);
    }

    @Override // aeb
    public final void c(long j, bta btaVar) {
        dk3 dk3Var = this.a;
        if (dk3Var.F0 == null) {
            btaVar.run();
            return;
        }
        dk3Var.Q4(false, true);
        dk3Var.R = true;
        dk3Var.fragmentView.invalidate();
        if (j == 0 || j == dk3Var.getUserConfig().e()) {
            dk3Var.F0.T.g1(0, 0);
        } else {
            dk3Var.F0.k(j);
        }
        dk3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, btaVar, (byte) 2));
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
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        dk3 dk3Var = this.a;
        ArrayList arrayList = dk3Var.K2;
        if (dk3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(qg7.a(((Long) dk3Var.K2.get(i3)).longValue(), 0L));
        }
        dk3Var.E2.q(dk3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void d1(CharSequence charSequence) {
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
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
