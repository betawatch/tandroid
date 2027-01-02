// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ri3 implements iy1, r79 {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ ri3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override // iy1
    public final boolean A0(long j) {
        return false;
    }

    @Override // iy1
    public final boolean C0() {
        return false;
    }

    @Override // iy1
    public final void E0(CharSequence charSequence, boolean z, boolean z2) {
        dk3 dk3Var = this.a;
        pm.i3(new uh3(dk3Var, (byte) 18), 100L);
        tda tdaVar = dk3Var.L2;
        if (tdaVar != null) {
            if (z) {
                if (tdaVar.h) {
                    tdaVar.e(charSequence, true);
                }
            } else {
                fe3 fe3Var = dk3Var.M2;
                if (fe3Var != null) {
                    pm.r(fe3Var);
                }
                fe3 fe3Var2 = new fe3(this, charSequence, (byte) 5);
                dk3Var.M2 = fe3Var2;
                pm.i3(fe3Var2, 1000L);
            }
        }
    }

    @Override // iy1
    public final boolean G0() {
        return false;
    }

    @Override // iy1
    public final void P(CharSequence charSequence, boolean z, int i, int i2, long j) {
        dk3 dk3Var = this.a;
        ArrayList arrayList = dk3Var.N2;
        if (dk3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(gg7.a(((Long) dk3Var.N2.get(i3)).longValue(), 0L));
        }
        dk3Var.H2.s(dk3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // iy1
    public final ohd S() {
        return null;
    }

    @Override // iy1
    public final boolean T0() {
        return false;
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        boolean z = view instanceof ww8;
        dk3 dk3Var = this.a;
        if (z) {
            ww8 ww8Var = (ww8) view;
            if (ww8Var.r0) {
                dk3Var.r5(ww8Var.getDialogId(), view);
                return true;
            }
        }
        mj3 mj3Var = dk3Var.G0;
        b78 b78Var = mj3Var.e0;
        return dk3Var.L4(view, i, f, mj3Var.h0);
    }

    @Override // iy1
    public final bu1 g0() {
        return null;
    }

    @Override // r79
    public final void h() {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // iy1
    public final boolean j0() {
        return true;
    }

    @Override // r79
    public final void m(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override // iy1
    public final boolean s() {
        return false;
    }

    @Override // iy1
    public final int v0() {
        return 0;
    }

    @Override // iy1
    public final int w() {
        return 0;
    }

    @Override // iy1
    public final i0d w0() {
        return null;
    }

    @Override // iy1
    public final ylc z() {
        return null;
    }

    @Override // iy1
    public final void A() {
    }

    @Override // iy1
    public final void F0() {
    }

    @Override // iy1
    public final void H() {
    }

    @Override // iy1
    public final void H0() {
    }

    @Override // iy1
    public final void I0() {
    }

    @Override // iy1
    public final void L0() {
    }

    @Override // iy1
    public final void M() {
    }

    @Override // iy1
    public final void X0() {
    }

    @Override // iy1
    public final void Z0() {
    }

    @Override // iy1
    public final void c0() {
    }

    @Override // iy1
    public final void e0() {
    }

    @Override // iy1
    public final void h1() {
    }

    @Override // iy1
    public final void i0() {
    }

    @Override // iy1
    public final void k0() {
    }

    @Override // iy1
    public final void l() {
    }

    @Override // iy1
    public final void n0() {
    }

    @Override // iy1
    public final void p() {
    }

    @Override // iy1
    public final void p0() {
    }

    @Override // iy1
    public final void p1() {
    }

    @Override // iy1
    public final void s1() {
    }

    @Override // iy1
    public final void v1() {
    }

    @Override // iy1
    public final void y1() {
    }

    @Override // iy1
    public final void B(float f) {
    }

    @Override // iy1
    public final void D(boolean z) {
    }

    @Override // iy1
    public final void S0(CharSequence charSequence) {
    }

    @Override // iy1
    public final void d0(boolean z) {
    }

    @Override // iy1
    public final void j1(int i) {
    }

    @Override // iy1
    public final void q1(boolean z) {
    }

    @Override // iy1
    public final void r0(int i) {
    }

    @Override // iy1
    public final void Z(float f, int i) {
    }

    @Override // iy1
    public final void R0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // iy1
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
