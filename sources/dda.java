// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dda extends sz0 implements tw7 {
    public final int O1;
    public final r8b P1;
    public final HashSet Q1;
    public final ma4 R1;
    public final FrameLayout S1;
    public final l61 T1;
    public g16 U1;
    public final u55 V1;
    public final u55 W1;
    public jmc X1;
    public hx5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dda(e eVar, long j, int i, r71 r71Var) {
        super(r3, eVar, new rz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        rz0 rz0Var = new rz0();
        rz0Var.f = 2;
        rz0Var.b = 3;
        rz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = hx5.e;
        Context context = getContext();
        u55 u55Var = new u55();
        this.V1 = u55Var;
        u55Var.a(p0c.u0(p0c.X5, this.H0));
        sm0 sm0Var = new sm0(u55Var, u55Var, u55Var);
        u55 u55Var2 = new u55();
        this.W1 = u55Var2;
        int i2 = p0c.U6;
        u55Var2.a(p0c.u0(i2, this.H0));
        sm0 sm0Var2 = new sm0(u55Var2, u55Var2, u55Var2);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        p0(p0c.u0(i2, this.H0));
        P0();
        this.O1 = i;
        this.P1 = new r8b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new cda(this, this.k1.w().a(1, R.drawable.ic_ab_other), j));
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.T1 = l61Var;
        l61Var.i(wi6.M0(2131750162, null), false, true);
        l61Var.setEnabled(false);
        l61Var.setStateListAnimator(null);
        l61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(l61Var, o6f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new b09(this, r71Var, (byte) 10));
        qm0 c = sm0Var.c(frameLayout2, null, false);
        c.q(v7e.j(this.H0));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        cdf.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, o6f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ym0 ym0Var = new ym0(sm0Var2.c(frameLayout, null, false));
        ym0Var.b(bm.M(40.0f), true);
        ym0Var.H = xw7.w3;
        frameLayout.setBackground(ym0Var);
        this.b.addView(frameLayout, o6f.e(-1, -2, 80));
        getContext();
        ma4 ma4Var = new ma4(3, false);
        this.R1 = ma4Var;
        ma4Var.O = new es0(this, (byte) 16);
        this.j1.setPadding(bm.M(9.0f) + this.s0, 0, bm.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(ma4Var);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 6));
        this.j1.l(new eq7(this, (byte) 20));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        this.X1.O(true);
        xw7.f(this.a).b(this, xw7.M3);
        U0();
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ys8(this, (byte) 20), this.H0);
        this.X1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return wi6.M0(2131750161, null);
    }

    public final void U0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        hx5 hx5Var = this.Y1;
        int i = hx5Var.a;
        int i2 = this.s0;
        int i3 = hx5Var.c + i2;
        int i4 = hx5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // ry0
    public final bhd V(bhd bhdVar) {
        this.Y1 = bm.J0(bhdVar, false);
        U0();
        return bhd.b;
    }

    public final boolean V0() {
        bi9 bi9Var = this.j1;
        if (bi9Var != null && bi9Var.H) {
            for (int i = 0; i < bi9Var.getChildCount(); i++) {
                if (bi9Var.getChildAt(i) instanceof po4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i != xw7.M3 || (jmcVar = this.X1) == null) {
            return;
        }
        jmcVar.O(true);
        if (V0()) {
            this.P1.a();
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        xw7.f(this.a).n(this, xw7.M3);
        super.dismiss();
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            u55 u55Var = this.V1;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.X5, this.H0));
            }
            u55 u55Var2 = this.W1;
            if (u55Var2 != null) {
                u55Var2.a(p0c.u0(p0c.U6, this.H0));
            }
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            p0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
