// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class io3 implements t12, dvb {
    public final /* synthetic */ zp3 a;

    public /* synthetic */ io3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    @Override // t12
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
        zp3 zp3Var = this.a;
        an.i3(new kn3(zp3Var, (byte) 18), 100L);
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            if (z) {
                if (kxaVar.h) {
                    kxaVar.e(charSequence, true);
                }
            } else {
                uj3 uj3Var = zp3Var.M2;
                if (uj3Var != null) {
                    an.r(uj3Var);
                }
                uj3 uj3Var2 = new uj3(this, charSequence, (byte) 5);
                zp3Var.M2 = uj3Var2;
                an.i3(uj3Var2, 1000L);
            }
        }
    }

    @Override // t12
    public final gx1 D() {
        return null;
    }

    @Override // t12
    public final boolean E0() {
        return false;
    }

    @Override // t12
    public final boolean N() {
        return true;
    }

    @Override // t12
    public final boolean V0() {
        return false;
    }

    @Override // dvb
    public final hvb b(long j) {
        oo3 oo3Var = this.a.I0;
        return hvb.c(oo3Var != null ? oo3Var.e(j) : null);
    }

    @Override // t12
    public final boolean d() {
        return false;
    }

    @Override // t12
    public final int e() {
        return 0;
    }

    @Override // t12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // dvb
    public final void i(long j, l6a l6aVar) {
        zp3 zp3Var = this.a;
        if (zp3Var.I0 == null) {
            l6aVar.run();
            return;
        }
        zp3Var.Z4(false, true);
        zp3Var.U = true;
        zp3Var.fragmentView.invalidate();
        if (j == 0 || j == zp3Var.getUserConfig().e()) {
            zp3Var.I0.W.g1(0, 0);
        } else {
            zp3Var.I0.k(j);
        }
        zp3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, l6aVar, (byte) 2));
    }

    @Override // t12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        zp3 zp3Var = this.a;
        ArrayList arrayList = zp3Var.N2;
        if (zp3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(zs7.a(((Long) zp3Var.N2.get(i3)).longValue(), 0L));
        }
        zp3Var.H2.s(zp3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // t12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // t12
    public final int s0() {
        return 0;
    }

    @Override // t12
    public final TL_stories.StoryItem w0() {
        return null;
    }

    @Override // t12
    public final boolean x0(long j) {
        return false;
    }

    @Override // t12
    public final boolean z0() {
        return false;
    }

    @Override // t12
    public final void C0() {
    }

    @Override // t12
    public final void F0() {
    }

    @Override // t12
    public final void G0() {
    }

    @Override // t12
    public final void H0() {
    }

    @Override // t12
    public final void I() {
    }

    @Override // t12
    public final void S() {
    }

    @Override // t12
    public final void X0() {
    }

    @Override // t12
    public final void Y() {
    }

    @Override // t12
    public final void a() {
    }

    @Override // t12
    public final void a1() {
    }

    @Override // t12
    public final void c() {
    }

    @Override // t12
    public final void c0() {
    }

    @Override // t12
    public final void d1() {
    }

    @Override // t12
    public final void g() {
    }

    @Override // t12
    public final void l() {
    }

    @Override // t12
    public final void m() {
    }

    @Override // t12
    public final void n1() {
    }

    @Override // t12
    public final void q1() {
    }

    @Override // t12
    public final void t1() {
    }

    @Override // t12
    public final void v() {
    }

    @Override // t12
    public final void z() {
    }

    @Override // t12
    public final void z1() {
    }

    @Override // t12
    public final void K0(CharSequence charSequence) {
    }

    @Override // t12
    public final void e1(int i) {
    }

    @Override // t12
    public final void h(float f) {
    }

    @Override // t12
    public final void k(boolean z) {
    }

    @Override // t12
    public final void m0(int i) {
    }

    @Override // t12
    public final void o1(boolean z) {
    }

    @Override // t12
    public final void x(boolean z) {
    }

    @Override // t12
    public final void s(float f, int i) {
    }

    @Override // t12
    public final void J0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // t12
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
