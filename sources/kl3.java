// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kl3 implements yz1, bf9 {
    public final /* synthetic */ zm3 a;

    public /* synthetic */ kl3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override // yz1
    public final pv1 D() {
        return null;
    }

    @Override // yz1
    public final boolean I0() {
        return false;
    }

    @Override // yz1
    public final boolean M() {
        return true;
    }

    @Override // yz1
    public final boolean d() {
        return false;
    }

    @Override // bf9
    public final boolean e(float f, float f2, int i, View view) {
        boolean z = view instanceof t39;
        zm3 zm3Var = this.a;
        if (z) {
            t39 t39Var = (t39) view;
            if (t39Var.r0) {
                zm3Var.q5(t39Var.getDialogId(), view);
                return true;
            }
        }
        hm3 hm3Var = zm3Var.G0;
        sc8 sc8Var = hm3Var.e0;
        return zm3Var.L4(view, i, f, hm3Var.h0);
    }

    @Override // yz1
    public final int f() {
        return 0;
    }

    @Override // yz1
    public final cic g() {
        return null;
    }

    @Override // yz1
    public final int g0() {
        return 0;
    }

    @Override // bf9
    public final void j() {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // yz1
    public final TL_stories.StoryItem j0() {
        return null;
    }

    @Override // yz1
    public final boolean l0(long j) {
        return false;
    }

    @Override // yz1
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        zm3 zm3Var = this.a;
        ArrayList arrayList = zm3Var.N2;
        if (zm3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(wl7.a(((Long) zm3Var.N2.get(i3)).longValue(), 0L));
        }
        zm3Var.H2.t(zm3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // yz1
    public final boolean o0() {
        return false;
    }

    @Override // bf9
    public final void p(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override // yz1
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        zm3 zm3Var = this.a;
        nm.i3(new nk3(zm3Var, (byte) 18), 100L);
        ana anaVar = zm3Var.L2;
        if (anaVar != null) {
            if (z) {
                if (anaVar.h) {
                    anaVar.e(charSequence, true);
                }
            } else {
                zg3 zg3Var = zm3Var.M2;
                if (zg3Var != null) {
                    nm.r(zg3Var);
                }
                zg3 zg3Var2 = new zg3(this, charSequence, (byte) 5);
                zm3Var.M2 = zg3Var2;
                nm.i3(zg3Var2, 1000L);
            }
        }
    }

    @Override // yz1
    public final o6d q() {
        return null;
    }

    @Override // yz1
    public final boolean u0() {
        return false;
    }

    @Override // yz1
    public final void A0() {
    }

    @Override // yz1
    public final void B() {
    }

    @Override // yz1
    public final void B0() {
    }

    @Override // yz1
    public final void G() {
    }

    @Override // yz1
    public final void J0() {
    }

    @Override // yz1
    public final void K0() {
    }

    @Override // yz1
    public final void N0() {
    }

    @Override // yz1
    public final void Q0() {
    }

    @Override // yz1
    public final void S() {
    }

    @Override // yz1
    public final void U() {
    }

    @Override // yz1
    public final void V() {
    }

    @Override // yz1
    public final void a() {
    }

    @Override // yz1
    public final void b() {
    }

    @Override // yz1
    public final void h() {
    }

    @Override // yz1
    public final void l() {
    }

    @Override // yz1
    public final void l1() {
    }

    @Override // yz1
    public final void m() {
    }

    @Override // yz1
    public final void q0() {
    }

    @Override // yz1
    public final void r1() {
    }

    @Override // yz1
    public final void u1() {
    }

    @Override // yz1
    public final void x() {
    }

    @Override // yz1
    public final void z0() {
    }

    @Override // yz1
    public final void F0(CharSequence charSequence) {
    }

    @Override // yz1
    public final void O0(int i) {
    }

    @Override // yz1
    public final void R0(boolean z) {
    }

    @Override // yz1
    public final void a0(int i) {
    }

    @Override // yz1
    public final void i(float f) {
    }

    @Override // yz1
    public final void k(boolean z) {
    }

    @Override // yz1
    public final void y(boolean z) {
    }

    @Override // yz1
    public final void v(float f, int i) {
    }

    @Override // yz1
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // yz1
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
