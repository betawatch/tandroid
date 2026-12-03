// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s7a extends mz0 implements as7 {
    public final int O1;
    public final t2b P1;
    public final HashSet Q1;
    public final s94 R1;
    public final FrameLayout S1;
    public final b61 T1;
    public dy5 U1;
    public final z25 V1;
    public final z25 W1;
    public lfc X1;
    public gu5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s7a(e eVar, long j, int i, h71 h71Var) {
        super(r3, eVar, new lz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        lz0 lz0Var = new lz0();
        lz0Var.f = 2;
        lz0Var.b = 3;
        lz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = gu5.e;
        Context context = getContext();
        z25 z25Var = new z25();
        this.V1 = z25Var;
        z25Var.a(wtb.v0(wtb.d6, this.H0));
        jm0 jm0Var = new jm0(z25Var, z25Var, z25Var);
        z25 z25Var2 = new z25();
        this.W1 = z25Var2;
        int i2 = wtb.a7;
        z25Var2.a(wtb.v0(i2, this.H0));
        jm0 jm0Var2 = new jm0(z25Var2, z25Var2, z25Var2);
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        o0(wtb.v0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new t2b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new r7a(this, this.k1.w().a(1, R.drawable.ic_ab_other), j));
        b61 b61Var = new b61(this.H0, getContext(), true);
        this.T1 = b61Var;
        b61Var.i(qf6.M0(2131750201, null), false, true);
        b61Var.setEnabled(false);
        b61Var.setStateListAnimator(null);
        b61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(b61Var, sye.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new w29(this, h71Var, (byte) 8));
        hm0 c = jm0Var.c(frameLayout2, null, false);
        c.q(h0e.j(this.H0));
        c.s(pl.M(28.0f));
        c.r(pl.M(5.0f));
        frameLayout2.setBackground(c);
        d5f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, sye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        pm0 pm0Var = new pm0(jm0Var2.c(frameLayout, null, false));
        pm0Var.b(pl.M(40.0f), true);
        pm0Var.H = es7.w3;
        frameLayout.setBackground(pm0Var);
        this.b.addView(frameLayout, sye.e(-1, -2, 80));
        getContext();
        s94 s94Var = new s94(3, false);
        this.R1 = s94Var;
        s94Var.O = new bs1(this, (byte) 15);
        this.j1.setPadding(pl.M(9.0f) + this.s0, 0, pl.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(s94Var);
        this.j1.setOnItemClickListener(new d99(this, (byte) 5));
        this.j1.j(new mu7(this, (byte) 18));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        this.X1.O(true);
        es7.f(this.a).b(this, es7.H3);
        T0();
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 19), this.H0);
        this.X1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return qf6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(pl.M(9.0f) + this.Y1.a + this.s0, 0, pl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        gu5 gu5Var = this.Y1;
        int i = gu5Var.a;
        int i2 = this.s0;
        int i3 = gu5Var.c + i2;
        int i4 = gu5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        mc9 mc9Var = this.j1;
        if (mc9Var != null && mc9Var.H) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                if (mc9Var.getChildAt(i) instanceof mn4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ly0
    public final d9d V(d9d d9dVar) {
        this.Y1 = pl.I0(d9dVar, false);
        T0();
        return d9d.b;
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

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        es7.f(this.a).n(this, es7.H3);
        super.dismiss();
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            z25 z25Var = this.V1;
            if (z25Var != null) {
                z25Var.a(wtb.v0(wtb.d6, this.H0));
            }
            z25 z25Var2 = this.W1;
            if (z25Var2 != null) {
                z25Var2.a(wtb.v0(wtb.a7, this.H0));
            }
            int v0 = wtb.v0(wtb.a7, this.H0);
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
