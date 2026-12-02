// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s7a extends lz0 implements as7 {
    public final int O1;
    public final t2b P1;
    public final HashSet Q1;
    public final r94 R1;
    public final FrameLayout S1;
    public final a61 T1;
    public cy5 U1;
    public final y25 V1;
    public final y25 W1;
    public lfc X1;
    public fu5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s7a(e eVar, long j, int i, g71 g71Var) {
        super(r3, eVar, new kz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        kz0 kz0Var = new kz0();
        kz0Var.f = 2;
        kz0Var.b = 3;
        kz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = fu5.e;
        Context context = getContext();
        y25 y25Var = new y25();
        this.V1 = y25Var;
        y25Var.a(xtb.v0(xtb.d6, this.H0));
        im0 im0Var = new im0(y25Var, y25Var, y25Var);
        y25 y25Var2 = new y25();
        this.W1 = y25Var2;
        int i2 = xtb.a7;
        y25Var2.a(xtb.v0(i2, this.H0));
        im0 im0Var2 = new im0(y25Var2, y25Var2, y25Var2);
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        o0(xtb.v0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new t2b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new r7a(this, this.k1.w().a(1, R.drawable.ic_ab_other), j));
        a61 a61Var = new a61(this.H0, getContext(), true);
        this.T1 = a61Var;
        a61Var.i(pf6.M0(2131750201, null), false, true);
        a61Var.setEnabled(false);
        a61Var.setStateListAnimator(null);
        a61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        frameLayout2.addView(a61Var, tye.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new w29(this, g71Var, (byte) 8));
        gm0 c = im0Var.c(frameLayout2, null, false);
        c.q(i0e.j(this.H0));
        c.s(ol.M(28.0f));
        c.r(ol.M(5.0f));
        frameLayout2.setBackground(c);
        e5f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, tye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        om0 om0Var = new om0(im0Var2.c(frameLayout, null, false));
        om0Var.b(ol.M(40.0f), true);
        om0Var.H = es7.w3;
        frameLayout.setBackground(om0Var);
        this.b.addView(frameLayout, tye.e(-1, -2, 80));
        getContext();
        r94 r94Var = new r94(3, false);
        this.R1 = r94Var;
        r94Var.O = new as1(this, (byte) 15);
        this.j1.setPadding(ol.M(9.0f) + this.s0, 0, ol.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(r94Var);
        this.j1.setOnItemClickListener(new d99(this, (byte) 5));
        this.j1.j(new mu7(this, (byte) 18));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.X1.O(true);
        es7.f(this.a).b(this, es7.H3);
        T0();
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 19), this.H0);
        this.X1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(ol.M(9.0f) + this.Y1.a + this.s0, 0, ol.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        fu5 fu5Var = this.Y1;
        int i = fu5Var.a;
        int i2 = this.s0;
        int i3 = fu5Var.c + i2;
        int i4 = fu5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        mc9 mc9Var = this.j1;
        if (mc9Var != null && mc9Var.H) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                if (mc9Var.getChildAt(i) instanceof ln4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ky0
    public final e9d V(e9d e9dVar) {
        this.Y1 = ol.I0(e9dVar, false);
        T0();
        return e9d.b;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if (i != es7.H3 || (lfcVar = this.X1) == null) {
            return;
        }
        lfcVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        es7.f(this.a).n(this, es7.H3);
        super.dismiss();
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            y25 y25Var = this.V1;
            if (y25Var != null) {
                y25Var.a(xtb.v0(xtb.d6, this.H0));
            }
            y25 y25Var2 = this.W1;
            if (y25Var2 != null) {
                y25Var2.a(xtb.v0(xtb.a7, this.H0));
            }
            int v0 = xtb.v0(xtb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
