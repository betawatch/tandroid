// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mka extends e11 implements a38 {
    public final int R1;
    public final jgb S1;
    public final HashSet T1;
    public final we4 U1;
    public final FrameLayout V1;
    public final z71 W1;
    public y66 X1;
    public final bb5 Y1;
    public final bb5 Z1;
    public wde a2;
    public t26 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mka(e eVar, long j, int i, f91 f91Var) {
        super(r3, eVar, new d11(r4));
        Activity parentActivity = eVar.getParentActivity();
        d11 d11Var = new d11();
        d11Var.f = 2;
        d11Var.b = 3;
        d11Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = t26.e;
        Context context = getContext();
        bb5 bb5Var = new bb5();
        this.Y1 = bb5Var;
        bb5Var.a(ord.u0(ord.X5, this.K0));
        go0 go0Var = new go0(bb5Var, bb5Var, bb5Var);
        bb5 bb5Var2 = new bb5();
        this.Z1 = bb5Var2;
        int i2 = ord.U6;
        bb5Var2.a(ord.u0(i2, this.K0));
        go0 go0Var2 = new go0(bb5Var2, bb5Var2, bb5Var2);
        this.E1 = false;
        this.D1 = an.M(12.0f);
        p0(ord.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new jgb(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new lka(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        z71 z71Var = new z71(this.K0, getContext(), true);
        this.W1 = z71Var;
        z71Var.i(qo6.M0(2131750128, null), false, true);
        z71Var.setEnabled(false);
        z71Var.setStateListAnimator(null);
        z71Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(z71Var, tzg.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new n69(this, f91Var, (byte) 10));
        eo0 c = go0Var.c(frameLayout2, null, false);
        c.q(r1g.j(this.K0));
        c.s(an.M(28.0f));
        c.r(an.M(5.0f));
        frameLayout2.setBackground(c);
        m6h.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, tzg.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        no0 no0Var = new no0(go0Var2.c(frameLayout, null, false));
        no0Var.b(an.M(40.0f), true);
        no0Var.K = e38.w3;
        frameLayout.setBackground(no0Var);
        this.b.addView(frameLayout, tzg.e(-1, -2, 80));
        getContext();
        we4 we4Var = new we4(3, false);
        this.U1 = we4Var;
        we4Var.O = new rt0(this, (byte) 16);
        this.m1.setPadding(an.M(9.0f) + this.v0, 0, an.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(we4Var);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 7));
        this.m1.l(new bk7(this, (byte) 21));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        this.a2.O(true);
        e38.f(this.a).b(this, e38.M3);
        U0();
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new hz8(this, (byte) 20), this.K0);
        this.a2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(an.M(9.0f) + this.b2.a + this.v0, 0, an.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        t26 t26Var = this.b2;
        int i = t26Var.a;
        int i2 = this.v0;
        int i3 = t26Var.c + i2;
        int i4 = t26Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // d01
    public final w9f V(w9f w9fVar) {
        this.b2 = an.J0(w9fVar, false);
        U0();
        return w9f.b;
    }

    public final boolean V0() {
        oo9 oo9Var = this.m1;
        if (oo9Var != null && oo9Var.K) {
            for (int i = 0; i < oo9Var.getChildCount(); i++) {
                if (oo9Var.getChildAt(i) instanceof it4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i != e38.M3 || (wdeVar = this.a2) == null) {
            return;
        }
        wdeVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        e38.f(this.a).n(this, e38.M3);
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            bb5 bb5Var = this.Y1;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.X5, this.K0));
            }
            bb5 bb5Var2 = this.Z1;
            if (bb5Var2 != null) {
                bb5Var2.a(ord.u0(ord.U6, this.K0));
            }
            int u0 = ord.u0(ord.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
