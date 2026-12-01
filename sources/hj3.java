// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hj3 implements mz1, lgb {
    public final /* synthetic */ yk3 a;

    public /* synthetic */ hj3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    @Override // mz1
    public final int B0() {
        return 0;
    }

    @Override // mz1
    public final TL_stories.StoryItem C0() {
        return null;
    }

    @Override // mz1
    public final boolean E0(long j) {
        return false;
    }

    @Override // mz1
    public final boolean G0() {
        return false;
    }

    @Override // mz1
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        yk3 yk3Var = this.a;
        gl.e3(new hi3(yk3Var, (byte) 18), 100L);
        qja qjaVar = yk3Var.I2;
        if (qjaVar != null) {
            if (z) {
                if (qjaVar.h) {
                    qjaVar.e(charSequence, true);
                }
            } else {
                bi3 bi3Var = yk3Var.J2;
                if (bi3Var != null) {
                    gl.r(bi3Var);
                }
                bi3 bi3Var2 = new bi3(this, charSequence, (byte) 3);
                yk3Var.J2 = bi3Var2;
                gl.e3(bi3Var2, 1000L);
            }
        }
    }

    @Override // mz1
    public final dv1 J() {
        return null;
    }

    @Override // mz1
    public final boolean K0() {
        return false;
    }

    @Override // lgb
    public final pgb b(long j) {
        nj3 nj3Var = this.a.F0;
        return pgb.c(nj3Var != null ? nj3Var.e(j) : null);
    }

    @Override // mz1
    public final boolean b0() {
        return true;
    }

    @Override // lgb
    public final void c(long j, nva nvaVar) {
        yk3 yk3Var = this.a;
        if (yk3Var.F0 == null) {
            nvaVar.run();
            return;
        }
        yk3Var.Q4(false, true);
        yk3Var.R = true;
        yk3Var.fragmentView.invalidate();
        if (j == 0 || j == yk3Var.getUserConfig().e()) {
            yk3Var.F0.T.g1(0, 0);
        } else {
            yk3Var.F0.k(j);
        }
        yk3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, nvaVar, (byte) 2));
    }

    @Override // mz1
    public final boolean d1() {
        return false;
    }

    @Override // mz1
    public final boolean i() {
        return false;
    }

    @Override // mz1
    public final int j() {
        return 0;
    }

    @Override // mz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // mz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        yk3 yk3Var = this.a;
        ArrayList arrayList = yk3Var.K2;
        if (yk3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ui7.a(((Long) yk3Var.K2.get(i3)).longValue(), 0L));
        }
        yk3Var.E2.q(yk3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // mz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // mz1
    public final void A1() {
    }

    @Override // mz1
    public final void B() {
    }

    @Override // mz1
    public final void C(boolean z) {
    }

    @Override // mz1
    public final void E1(boolean z) {
    }

    @Override // mz1
    public final void G1() {
    }

    @Override // mz1
    public final void H1() {
    }

    @Override // mz1
    public final void I() {
    }

    @Override // mz1
    public final void I0() {
    }

    @Override // mz1
    public final void L() {
    }

    @Override // mz1
    public final void O0() {
    }

    @Override // mz1
    public final void R1() {
    }

    @Override // mz1
    public final void W0() {
    }

    @Override // mz1
    public final void Y0() {
    }

    @Override // mz1
    public final void a() {
    }

    @Override // mz1
    public final void c0() {
    }

    @Override // mz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // mz1
    public final void e() {
    }

    @Override // mz1
    public final void e1() {
    }

    @Override // mz1
    public final void f0() {
    }

    @Override // mz1
    public final void j1() {
    }

    @Override // mz1
    public final void n() {
    }

    @Override // mz1
    public final void n0() {
    }

    @Override // mz1
    public final void o(float f) {
    }

    @Override // mz1
    public final void p(boolean z) {
    }

    @Override // mz1
    public final void r() {
    }

    @Override // mz1
    public final void s1() {
    }

    @Override // mz1
    public final void v() {
    }

    @Override // mz1
    public final void v1(int i) {
    }

    @Override // mz1
    public final void z0(int i) {
    }

    @Override // mz1
    public final void y(float f, int i) {
    }

    @Override // mz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // mz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
