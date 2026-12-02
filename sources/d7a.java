// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class d7a extends zy0 implements kr7 {
    public final int O1;
    public final a2b P1;
    public final HashSet Q1;
    public final w84 R1;
    public final FrameLayout S1;
    public final o51 T1;
    public hx5 U1;
    public final d25 V1;
    public final d25 W1;
    public qec X1;
    public kt5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d7a(e eVar, long j, int i, u61 u61Var) {
        super(r3, eVar, new yy0(r4));
        Activity parentActivity = eVar.getParentActivity();
        yy0 yy0Var = new yy0();
        yy0Var.f = 2;
        yy0Var.b = 3;
        yy0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = kt5.e;
        Context context = getContext();
        d25 d25Var = new d25();
        this.V1 = d25Var;
        d25Var.a(etb.v0(etb.d6, this.H0));
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        d25 d25Var2 = new d25();
        this.W1 = d25Var2;
        int i2 = etb.a7;
        d25Var2.a(etb.v0(i2, this.H0));
        wl0 wl0Var2 = new wl0(d25Var2, d25Var2, d25Var2);
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        o0(etb.v0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new a2b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new c7a(this, this.k1.x().a(1, R.drawable.ic_ab_other), j));
        o51 o51Var = new o51(this.H0, getContext(), true);
        this.T1 = o51Var;
        o51Var.i(ue6.M0(2131750201, null), false, true);
        o51Var.setEnabled(false);
        o51Var.setStateListAnimator(null);
        o51Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(o51Var, vxe.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new f29(this, u61Var, (byte) 8));
        ul0 c = wl0Var.c(frameLayout2, null, false);
        c.q(izd.j(this.H0));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout2.setBackground(c);
        g4f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, vxe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        cm0 cm0Var = new cm0(wl0Var2.c(frameLayout, null, false));
        cm0Var.b(gl.M(40.0f), true);
        cm0Var.H = or7.w3;
        frameLayout.setBackground(cm0Var);
        this.b.addView(frameLayout, vxe.e(-1, -2, 80));
        getContext();
        w84 w84Var = new w84(3, false);
        this.R1 = w84Var;
        w84Var.O = new nr1(this, (byte) 15);
        this.j1.setPadding(gl.M(9.0f) + this.s0, 0, gl.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(w84Var);
        this.j1.setOnItemClickListener(new l89(this, (byte) 5));
        this.j1.j(new wt7(this, (byte) 18));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.X1.O(true);
        or7.f(this.a).b(this, or7.H3);
        T0();
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new cn8(this, (byte) 19), this.H0);
        this.X1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ue6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(gl.M(9.0f) + this.Y1.a + this.s0, 0, gl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        kt5 kt5Var = this.Y1;
        int i = kt5Var.a;
        int i2 = this.s0;
        int i3 = kt5Var.c + i2;
        int i4 = kt5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        ub9 ub9Var = this.j1;
        if (ub9Var != null && ub9Var.H) {
            for (int i = 0; i < ub9Var.getChildCount(); i++) {
                if (ub9Var.getChildAt(i) instanceof rm4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // yx0
    public final f8d V(f8d f8dVar) {
        this.Y1 = gl.I0(f8dVar, false);
        T0();
        return f8d.b;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if (i != or7.H3 || (qecVar = this.X1) == null) {
            return;
        }
        qecVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        or7.f(this.a).n(this, or7.H3);
        super.dismiss();
    }

    @Override // yx0
    public final void l0() {
        super.l0();
        try {
            d25 d25Var = this.V1;
            if (d25Var != null) {
                d25Var.a(etb.v0(etb.d6, this.H0));
            }
            d25 d25Var2 = this.W1;
            if (d25Var2 != null) {
                d25Var2.a(etb.v0(etb.a7, this.H0));
            }
            int v0 = etb.v0(etb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
