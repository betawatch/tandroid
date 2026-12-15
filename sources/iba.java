// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class iba extends wz0 implements qv7 {
    public final int O1;
    public final x6b P1;
    public final HashSet Q1;
    public final pa4 R1;
    public final FrameLayout S1;
    public final o61 T1;
    public v06 U1;
    public final l55 V1;
    public final l55 W1;
    public vjc X1;
    public xw5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iba(e eVar, long j, int i, u71 u71Var) {
        super(r3, eVar, new vz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.f = 2;
        vz0Var.b = 3;
        vz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = xw5.e;
        Context context = getContext();
        l55 l55Var = new l55();
        this.V1 = l55Var;
        l55Var.a(gyb.u0(gyb.X5, this.H0));
        tm0 tm0Var = new tm0(l55Var, l55Var, l55Var);
        l55 l55Var2 = new l55();
        this.W1 = l55Var2;
        int i2 = gyb.U6;
        l55Var2.a(gyb.u0(i2, this.H0));
        tm0 tm0Var2 = new tm0(l55Var2, l55Var2, l55Var2);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        o0(gyb.u0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new x6b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new hba(this, this.k1.x().a(1, R.drawable.ic_ab_other), j));
        o61 o61Var = new o61(this.H0, getContext(), true);
        this.T1 = o61Var;
        o61Var.i(ki6.M0(2131750199, null), false, true);
        o61Var.setEnabled(false);
        o61Var.setStateListAnimator(null);
        o61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(o61Var, l3f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new ny8(this, u71Var, (byte) 10));
        rm0 c = tm0Var.c(frameLayout2, null, false);
        c.q(u4e.j(this.H0));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        v9f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, l3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(tm0Var2.c(frameLayout, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = uv7.w3;
        frameLayout.setBackground(an0Var);
        this.b.addView(frameLayout, l3f.e(-1, -2, 80));
        getContext();
        pa4 pa4Var = new pa4(3, false);
        this.R1 = pa4Var;
        pa4Var.O = new is1(this, (byte) 15);
        this.j1.setPadding(bm.M(9.0f) + this.s0, 0, bm.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(pa4Var);
        this.j1.setOnItemClickListener(new jc9(this, (byte) 6));
        this.j1.k(new cp7(this, (byte) 20));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.X1.O(true);
        uv7.f(this.a).b(this, uv7.J3);
        T0();
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new ir8(this, (byte) 20), this.H0);
        this.X1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131750198, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        xw5 xw5Var = this.Y1;
        int i = xw5Var.a;
        int i2 = this.s0;
        int i3 = xw5Var.c + i2;
        int i4 = xw5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        gg9 gg9Var = this.j1;
        if (gg9Var != null && gg9Var.H) {
            for (int i = 0; i < gg9Var.getChildCount(); i++) {
                if (gg9Var.getChildAt(i) instanceof ro4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vy0
    public final rdd V(rdd rddVar) {
        this.Y1 = bm.I0(rddVar, false);
        T0();
        return rdd.b;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vjc vjcVar;
        if (i != uv7.J3 || (vjcVar = this.X1) == null) {
            return;
        }
        vjcVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        uv7.f(this.a).n(this, uv7.J3);
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            l55 l55Var = this.V1;
            if (l55Var != null) {
                l55Var.a(gyb.u0(gyb.X5, this.H0));
            }
            l55 l55Var2 = this.W1;
            if (l55Var2 != null) {
                l55Var2.a(gyb.u0(gyb.U6, this.H0));
            }
            int u0 = gyb.u0(gyb.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            o0(u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
