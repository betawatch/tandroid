// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gk3 implements e02, bjb {
    public final /* synthetic */ xl3 a;

    public /* synthetic */ gk3(xl3 xl3Var) {
        this.a = xl3Var;
    }

    @Override // e02
    public final vv1 D() {
        return null;
    }

    @Override // e02
    public final int I0() {
        return 0;
    }

    @Override // e02
    public final TL_stories.StoryItem K0() {
        return null;
    }

    @Override // e02
    public final boolean L0(long j) {
        return false;
    }

    @Override // e02
    public final boolean Q0() {
        return false;
    }

    @Override // e02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        xl3 xl3Var = this.a;
        ul.f3(new gj3(xl3Var, (byte) 18), 100L);
        zla zlaVar = xl3Var.I2;
        if (zlaVar != null) {
            if (z) {
                if (zlaVar.h) {
                    zlaVar.e(charSequence, true);
                }
            } else {
                aj3 aj3Var = xl3Var.J2;
                if (aj3Var != null) {
                    ul.r(aj3Var);
                }
                aj3 aj3Var2 = new aj3(this, charSequence, (byte) 3);
                xl3Var.J2 = aj3Var2;
                ul.f3(aj3Var2, 1000L);
            }
        }
    }

    @Override // e02
    public final boolean V0() {
        return false;
    }

    @Override // bjb
    public final fjb a(long j) {
        mk3 mk3Var = this.a.F0;
        return fjb.c(mk3Var != null ? mk3Var.e(j) : null);
    }

    @Override // bjb
    public final void b(long j, dya dyaVar) {
        xl3 xl3Var = this.a;
        if (xl3Var.F0 == null) {
            dyaVar.run();
            return;
        }
        xl3Var.R4(false, true);
        xl3Var.R = true;
        xl3Var.fragmentView.invalidate();
        if (j == 0 || j == xl3Var.getUserConfig().e()) {
            xl3Var.F0.T.g1(0, 0);
        } else {
            xl3Var.F0.k(j);
        }
        xl3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, dyaVar, (byte) 2));
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final boolean e0() {
        return true;
    }

    @Override // e02
    public final boolean g1() {
        return false;
    }

    @Override // e02
    public final int i() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        xl3 xl3Var = this.a;
        ArrayList arrayList = xl3Var.K2;
        if (xl3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(fk7.a(((Long) xl3Var.K2.get(i3)).longValue(), 0L));
        }
        xl3Var.E2.s(xl3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void C0(int i) {
    }

    @Override // e02
    public final void G1() {
    }

    @Override // e02
    public final void N1(int i) {
    }

    @Override // e02
    public final void O1() {
    }

    @Override // e02
    public final void P1(boolean z) {
    }

    @Override // e02
    public final void Q() {
    }

    @Override // e02
    public final void U0() {
    }

    @Override // e02
    public final void W1() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void Y1() {
    }

    @Override // e02
    public final void Z0() {
    }

    @Override // e02
    public final void b1() {
    }

    @Override // e02
    public final void b2() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void f1(CharSequence charSequence) {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // e02
    public final void k1() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void n(float f) {
    }

    @Override // e02
    public final void o(boolean z) {
    }

    @Override // e02
    public final void o0() {
    }

    @Override // e02
    public final void p() {
    }

    @Override // e02
    public final void s() {
    }

    @Override // e02
    public final void s1() {
    }

    @Override // e02
    public final void y() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // e02
    public final void x(float f, int i) {
    }

    @Override // e02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
