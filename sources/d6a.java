// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d6a extends sz0 implements ss7 {
    public final int R1;
    public final c0b S1;
    public final HashSet T1;
    public final h94 U1;
    public final FrameLayout V1;
    public final k61 W1;
    public wx5 X1;
    public final g45 Y1;
    public final g45 Z1;
    public kgf a2;
    public ut5 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d6a(e eVar, long j, int i, p71 p71Var) {
        super(r3, eVar, new rz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        rz0 rz0Var = new rz0();
        rz0Var.f = 2;
        rz0Var.b = 3;
        rz0Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = ut5.e;
        Context context = getContext();
        g45 g45Var = new g45();
        this.Y1 = g45Var;
        g45Var.a(ave.u0(ave.X5, this.K0));
        en0 en0Var = new en0(g45Var, g45Var, g45Var);
        g45 g45Var2 = new g45();
        this.Z1 = g45Var2;
        int i2 = ave.U6;
        g45Var2.a(ave.u0(i2, this.K0));
        en0 en0Var2 = new en0(g45Var2, g45Var2, g45Var2);
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        o0(ave.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new c0b(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new c6a(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        k61 k61Var = new k61(this.K0, getContext(), true);
        this.W1 = k61Var;
        k61Var.i(rf6.M0(2131750128, null), false, true);
        k61Var.setEnabled(false);
        k61Var.setStateListAnimator(null);
        k61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(k61Var, g2i.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new su8(this, p71Var, (byte) 9));
        cn0 c = en0Var.c(frameLayout2, null, false);
        c.q(u3h.j(this.K0));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        frameLayout2.setBackground(c);
        u8i.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, g2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ln0 ln0Var = new ln0(en0Var2.c(frameLayout, null, false));
        ln0Var.b(pm.M(40.0f), true);
        ln0Var.K = ws7.w3;
        frameLayout.setBackground(ln0Var);
        this.b.addView(frameLayout, g2i.e(-1, -2, 80));
        getContext();
        h94 h94Var = new h94(3, false);
        this.U1 = h94Var;
        h94Var.O = new rv(this, (byte) 19);
        this.m1.setPadding(pm.M(9.0f) + this.v0, 0, pm.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(h94Var);
        this.m1.setOnItemClickListener(new t39(this, (byte) 7));
        this.m1.l(new q87(this, (byte) 24));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        this.a2.O(true);
        ws7.f(this.a).b(this, ws7.M3);
        U0();
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new un8(this, (byte) 20), this.K0);
        this.a2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(pm.M(9.0f) + this.b2.a + this.v0, 0, pm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        ut5 ut5Var = this.b2;
        int i = ut5Var.a;
        int i2 = this.v0;
        int i3 = ut5Var.c + i2;
        int i4 = ut5Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // sy0
    public final qbg V(qbg qbgVar) {
        this.b2 = pm.J0(qbgVar, false);
        U0();
        return qbg.b;
    }

    public final boolean V0() {
        rb9 rb9Var = this.m1;
        if (rb9Var != null && rb9Var.K) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                if (rb9Var.getChildAt(i) instanceof zm4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if (i != ws7.M3 || (kgfVar = this.a2) == null) {
            return;
        }
        kgfVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        ws7.f(this.a).n(this, ws7.M3);
        super.dismiss();
    }

    @Override // sy0
    public final void l0() {
        super.l0();
        try {
            g45 g45Var = this.Y1;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.X5, this.K0));
            }
            g45 g45Var2 = this.Z1;
            if (g45Var2 != null) {
                g45Var2.a(ave.u0(ave.U6, this.K0));
            }
            int u0 = ave.u0(ave.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            o0(u0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
