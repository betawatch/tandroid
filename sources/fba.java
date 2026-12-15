// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fba extends wz0 implements nv7 {
    public final int O1;
    public final u6b P1;
    public final HashSet Q1;
    public final oa4 R1;
    public final FrameLayout S1;
    public final o61 T1;
    public s06 U1;
    public final i55 V1;
    public final i55 W1;
    public rjc X1;
    public uw5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fba(e eVar, long j, int i, u71 u71Var) {
        super(r3, eVar, new vz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.f = 2;
        vz0Var.b = 3;
        vz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = uw5.e;
        Context context = getContext();
        i55 i55Var = new i55();
        this.V1 = i55Var;
        i55Var.a(cyb.u0(cyb.X5, this.H0));
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        i55 i55Var2 = new i55();
        this.W1 = i55Var2;
        int i2 = cyb.U6;
        i55Var2.a(cyb.u0(i2, this.H0));
        tm0 tm0Var2 = new tm0(i55Var2, i55Var2, i55Var2);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        o0(cyb.u0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new u6b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new eba(this, this.k1.x().a(1, R.drawable.ic_ab_other), j));
        o61 o61Var = new o61(this.H0, getContext(), true);
        this.T1 = o61Var;
        o61Var.i(hi6.M0(2131750199, null), false, true);
        o61Var.setEnabled(false);
        o61Var.setStateListAnimator(null);
        o61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(o61Var, h3f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new ky8(this, u71Var, (byte) 10));
        rm0 c = tm0Var.c(frameLayout2, null, false);
        c.q(q4e.j(this.H0));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        r9f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, h3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(tm0Var2.c(frameLayout, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = rv7.w3;
        frameLayout.setBackground(an0Var);
        this.b.addView(frameLayout, h3f.e(-1, -2, 80));
        getContext();
        oa4 oa4Var = new oa4(3, false);
        this.R1 = oa4Var;
        oa4Var.O = new is1(this, (byte) 15);
        this.j1.setPadding(bm.M(9.0f) + this.s0, 0, bm.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(oa4Var);
        this.j1.setOnItemClickListener(new gc9(this, (byte) 6));
        this.j1.k(new zo7(this, (byte) 20));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.X1.O(true);
        rv7.f(this.a).b(this, rv7.J3);
        T0();
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, false, new fr8(this, (byte) 20), this.H0);
        this.X1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return hi6.M0(2131750198, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        uw5 uw5Var = this.Y1;
        int i = uw5Var.a;
        int i2 = this.s0;
        int i3 = uw5Var.c + i2;
        int i4 = uw5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        dg9 dg9Var = this.j1;
        if (dg9Var != null && dg9Var.H) {
            for (int i = 0; i < dg9Var.getChildCount(); i++) {
                if (dg9Var.getChildAt(i) instanceof qo4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vy0
    public final ndd V(ndd nddVar) {
        this.Y1 = bm.I0(nddVar, false);
        T0();
        return ndd.b;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rjc rjcVar;
        if (i != rv7.J3 || (rjcVar = this.X1) == null) {
            return;
        }
        rjcVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        rv7.f(this.a).n(this, rv7.J3);
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            i55 i55Var = this.V1;
            if (i55Var != null) {
                i55Var.a(cyb.u0(cyb.X5, this.H0));
            }
            i55 i55Var2 = this.W1;
            if (i55Var2 != null) {
                i55Var2.a(cyb.u0(cyb.U6, this.H0));
            }
            int u0 = cyb.u0(cyb.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            o0(u0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
