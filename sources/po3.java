// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class po3 implements a22, kvb {
    public final /* synthetic */ gq3 a;

    public /* synthetic */ po3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override // a22
    public final boolean B0() {
        return false;
    }

    @Override // a22
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        gq3 gq3Var = this.a;
        cn.h3(new rn3(gq3Var, (byte) 18), 100L);
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            if (z) {
                if (txaVar.h) {
                    txaVar.e(charSequence, true);
                }
            } else {
                dk3 dk3Var = gq3Var.M2;
                if (dk3Var != null) {
                    cn.r(dk3Var);
                }
                dk3 dk3Var2 = new dk3(this, charSequence, (byte) 5);
                gq3Var.M2 = dk3Var2;
                cn.h3(dk3Var2, 1000L);
            }
        }
    }

    @Override // a22
    public final boolean F0() {
        return false;
    }

    @Override // a22
    public final nx1 K() {
        return null;
    }

    @Override // a22
    public final boolean Y0() {
        return false;
    }

    @Override // a22
    public final boolean a0() {
        return true;
    }

    @Override // kvb
    public final ovb b(long j) {
        vo3 vo3Var = this.a.I0;
        return ovb.c(vo3Var != null ? vo3Var.e(j) : null);
    }

    @Override // a22
    public final boolean d() {
        return false;
    }

    @Override // a22
    public final int e() {
        return 0;
    }

    @Override // kvb
    public final void f(long j, yx9 yx9Var) {
        gq3 gq3Var = this.a;
        if (gq3Var.I0 == null) {
            yx9Var.run();
            return;
        }
        gq3Var.Z4(false, true);
        gq3Var.U = true;
        gq3Var.fragmentView.invalidate();
        if (j == 0 || j == gq3Var.getUserConfig().e()) {
            gq3Var.I0.W.g1(0, 0);
        } else {
            gq3Var.I0.k(j);
        }
        gq3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, yx9Var, (byte) 2));
    }

    @Override // a22
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // a22
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        gq3 gq3Var = this.a;
        ArrayList arrayList = gq3Var.N2;
        if (gq3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(dt7.a(((Long) gq3Var.N2.get(i3)).longValue(), 0L));
        }
        gq3Var.H2.t(gq3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // a22
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override // a22
    public final int w0() {
        return 0;
    }

    @Override // a22
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override // a22
    public final boolean z0(long j) {
        return false;
    }

    @Override // a22
    public final void A1() {
    }

    @Override // a22
    public final void B1() {
    }

    @Override // a22
    public final void C() {
    }

    @Override // a22
    public final void E0() {
    }

    @Override // a22
    public final void H0() {
    }

    @Override // a22
    public final void J0() {
    }

    @Override // a22
    public final void K0() {
    }

    @Override // a22
    public final void M() {
    }

    @Override // a22
    public final void a() {
    }

    @Override // a22
    public final void a1() {
    }

    @Override // a22
    public final void c() {
    }

    @Override // a22
    public final void f0() {
    }

    @Override // a22
    public final void h() {
    }

    @Override // a22
    public final void h0() {
    }

    @Override // a22
    public final void i1() {
    }

    @Override // a22
    public final void k0() {
    }

    @Override // a22
    public final void l1() {
    }

    @Override // a22
    public final void m() {
    }

    @Override // a22
    public final void n() {
    }

    @Override // a22
    public final void n1() {
    }

    @Override // a22
    public final void w() {
    }

    @Override // a22
    public final void z1() {
    }

    @Override // a22
    public final void W0(CharSequence charSequence) {
    }

    @Override // a22
    public final void i(float f) {
    }

    @Override // a22
    public final void l(boolean z) {
    }

    @Override // a22
    public final void m1(int i) {
    }

    @Override // a22
    public final void v0(int i) {
    }

    @Override // a22
    public final void v1(boolean z) {
    }

    @Override // a22
    public final void x(boolean z) {
    }

    @Override // a22
    public final void t(float f, int i) {
    }

    @Override // a22
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // a22
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
