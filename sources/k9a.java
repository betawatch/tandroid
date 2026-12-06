// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k9a extends rz0 implements ut7 {
    public final int O1;
    public final o4b P1;
    public final HashSet Q1;
    public final v94 R1;
    public final FrameLayout S1;
    public final g61 T1;
    public sy5 U1;
    public final n35 V1;
    public final n35 W1;
    public hhc X1;
    public uu5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k9a(e eVar, long j, int i, m71 m71Var) {
        super(r3, eVar, new qz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        qz0 qz0Var = new qz0();
        qz0Var.f = 2;
        qz0Var.b = 3;
        qz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = uu5.e;
        Context context = getContext();
        n35 n35Var = new n35();
        this.V1 = n35Var;
        n35Var.a(svb.w0(svb.d6, this.H0));
        nm0 nm0Var = new nm0(n35Var, n35Var, n35Var);
        n35 n35Var2 = new n35();
        this.W1 = n35Var2;
        int i2 = svb.a7;
        n35Var2.a(svb.w0(i2, this.H0));
        nm0 nm0Var2 = new nm0(n35Var2, n35Var2, n35Var2);
        this.B1 = false;
        this.A1 = ul.M(12.0f);
        o0(svb.w0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new o4b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new j9a(this, this.k1.x().a(1, R.drawable.ic_ab_other), j));
        g61 g61Var = new g61(this.H0, getContext(), true);
        this.T1 = g61Var;
        g61Var.i(fg6.M0(2131750202, null), false, true);
        g61Var.setEnabled(false);
        g61Var.setStateListAnimator(null);
        g61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout2.addView(g61Var, n0f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new x39(this, m71Var, (byte) 9));
        lm0 c = nm0Var.c(frameLayout2, null, false);
        c.q(c2e.j(this.H0));
        c.s(ul.M(28.0f));
        c.r(ul.M(5.0f));
        frameLayout2.setBackground(c);
        b7f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, n0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        um0 um0Var = new um0(nm0Var2.c(frameLayout, null, false));
        um0Var.b(ul.M(40.0f), true);
        um0Var.H = yt7.w3;
        frameLayout.setBackground(um0Var);
        this.b.addView(frameLayout, n0f.e(-1, -2, 80));
        getContext();
        v94 v94Var = new v94(3, false);
        this.R1 = v94Var;
        v94Var.O = new gs1(this, (byte) 15);
        this.j1.setPadding(ul.M(9.0f) + this.s0, 0, ul.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(v94Var);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 5));
        this.j1.j(new wr7(this, (byte) 19));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        this.X1.O(true);
        yt7.f(this.a).b(this, yt7.J3);
        T0();
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new hp8(this, (byte) 20), this.H0);
        this.X1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        return fg6.M0(2131750201, null);
    }

    public final void T0() {
        this.j1.setPadding(ul.M(9.0f) + this.Y1.a + this.s0, 0, ul.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        uu5 uu5Var = this.Y1;
        int i = uu5Var.a;
        int i2 = this.s0;
        int i3 = uu5Var.c + i2;
        int i4 = uu5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        ce9 ce9Var = this.j1;
        if (ce9Var != null && ce9Var.H) {
            for (int i = 0; i < ce9Var.getChildCount(); i++) {
                if (ce9Var.getChildAt(i) instanceof wn4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qy0
    public final zad V(zad zadVar) {
        this.Y1 = ul.I0(zadVar, false);
        T0();
        return zad.b;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if (i != yt7.J3 || (hhcVar = this.X1) == null) {
            return;
        }
        hhcVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        yt7.f(this.a).n(this, yt7.J3);
        super.dismiss();
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            n35 n35Var = this.V1;
            if (n35Var != null) {
                n35Var.a(svb.w0(svb.d6, this.H0));
            }
            n35 n35Var2 = this.W1;
            if (n35Var2 != null) {
                n35Var2.a(svb.w0(svb.a7, this.H0));
            }
            int w0 = svb.w0(svb.a7, this.H0);
            if (this.Z1 && w0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = w0;
            o0(w0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
