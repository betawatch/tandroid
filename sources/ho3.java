// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ho3 implements s12, eub {
    public final /* synthetic */ yp3 a;

    public /* synthetic */ ho3(yp3 yp3Var) {
        this.a = yp3Var;
    }

    @Override // s12
    public final fx1 D() {
        return null;
    }

    @Override // s12
    public final boolean D0() {
        return false;
    }

    @Override // s12
    public final boolean N() {
        return true;
    }

    @Override // s12
    public final boolean U0() {
        return false;
    }

    @Override // eub
    public final iub b(long j) {
        no3 no3Var = this.a.I0;
        return iub.c(no3Var != null ? no3Var.e(j) : null);
    }

    @Override // s12
    public final boolean d() {
        return false;
    }

    @Override // s12
    public final int e() {
        return 0;
    }

    @Override // s12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // eub
    public final void i(long j, f6a f6aVar) {
        yp3 yp3Var = this.a;
        if (yp3Var.I0 == null) {
            f6aVar.run();
            return;
        }
        yp3Var.Z4(false, true);
        yp3Var.U = true;
        yp3Var.fragmentView.invalidate();
        if (j == 0 || j == yp3Var.getUserConfig().e()) {
            yp3Var.I0.W.g1(0, 0);
        } else {
            yp3Var.I0.k(j);
        }
        yp3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, f6aVar, (byte) 2));
    }

    @Override // s12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        yp3 yp3Var = this.a;
        ArrayList arrayList = yp3Var.N2;
        if (yp3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ls7.a(((Long) yp3Var.N2.get(i3)).longValue(), 0L));
        }
        yp3Var.H2.s(yp3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // s12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // s12
    public final int r0() {
        return 0;
    }

    @Override // s12
    public final TL_stories.StoryItem v0() {
        return null;
    }

    @Override // s12
    public final boolean w0(long j) {
        return false;
    }

    @Override // s12
    public final boolean y0() {
        return false;
    }

    @Override // s12
    public final void z0(CharSequence charSequence, boolean z, boolean z2) {
        yp3 yp3Var = this.a;
        an.i3(new jn3(yp3Var, (byte) 18), 100L);
        kwa kwaVar = yp3Var.L2;
        if (kwaVar != null) {
            if (z) {
                if (kwaVar.h) {
                    kwaVar.e(charSequence, true);
                }
            } else {
                tj3 tj3Var = yp3Var.M2;
                if (tj3Var != null) {
                    an.r(tj3Var);
                }
                tj3 tj3Var2 = new tj3(this, charSequence, (byte) 5);
                yp3Var.M2 = tj3Var2;
                an.i3(tj3Var2, 1000L);
            }
        }
    }

    @Override // s12
    public final void B0() {
    }

    @Override // s12
    public final void E0() {
    }

    @Override // s12
    public final void F0() {
    }

    @Override // s12
    public final void G0() {
    }

    @Override // s12
    public final void I() {
    }

    @Override // s12
    public final void S() {
    }

    @Override // s12
    public final void W0() {
    }

    @Override // s12
    public final void X() {
    }

    @Override // s12
    public final void Z0() {
    }

    @Override // s12
    public final void a() {
    }

    @Override // s12
    public final void b0() {
    }

    @Override // s12
    public final void c() {
    }

    @Override // s12
    public final void c1() {
    }

    @Override // s12
    public final void g() {
    }

    @Override // s12
    public final void l() {
    }

    @Override // s12
    public final void m() {
    }

    @Override // s12
    public final void m1() {
    }

    @Override // s12
    public final void p1() {
    }

    @Override // s12
    public final void s1() {
    }

    @Override // s12
    public final void v() {
    }

    @Override // s12
    public final void y1() {
    }

    @Override // s12
    public final void z() {
    }

    @Override // s12
    public final void J0(CharSequence charSequence) {
    }

    @Override // s12
    public final void d1(int i) {
    }

    @Override // s12
    public final void h(float f) {
    }

    @Override // s12
    public final void k(boolean z) {
    }

    @Override // s12
    public final void l0(int i) {
    }

    @Override // s12
    public final void n1(boolean z) {
    }

    @Override // s12
    public final void x(boolean z) {
    }

    @Override // s12
    public final void s(float f, int i) {
    }

    @Override // s12
    public final void I0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // s12
    public final void o1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
