// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dca extends d01 implements ax7 {
    public final int R1;
    public final y6b S1;
    public final HashSet T1;
    public final ib4 U1;
    public final FrameLayout V1;
    public final w61 W1;
    public h16 X1;
    public final a75 Y1;
    public final a75 Z1;
    public f8f a2;
    public ex5 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dca(e eVar, long j, int i, b81 b81Var) {
        super(r3, eVar, new c01(r4));
        Activity parentActivity = eVar.getParentActivity();
        c01 c01Var = new c01();
        c01Var.f = 2;
        c01Var.b = 3;
        c01Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = ex5.e;
        Context context = getContext();
        a75 a75Var = new a75();
        this.Y1 = a75Var;
        a75Var.a(yle.u0(yle.X5, this.K0));
        kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
        a75 a75Var2 = new a75();
        this.Z1 = a75Var2;
        int i2 = yle.U6;
        a75Var2.a(yle.u0(i2, this.K0));
        kn0 kn0Var2 = new kn0(a75Var2, a75Var2, a75Var2);
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        p0(yle.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new y6b(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new cca(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        w61 w61Var = new w61(this.K0, getContext(), true);
        this.W1 = w61Var;
        w61Var.i(fj6.M0(2131750128, null), false, true);
        w61Var.setEnabled(false);
        w61Var.setStateListAnimator(null);
        w61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(w61Var, euh.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new rz8(this, b81Var, (byte) 10));
        in0 c = kn0Var.c(frameLayout2, null, false);
        c.q(awg.j(this.K0));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        frameLayout2.setBackground(c);
        u0i.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, euh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(kn0Var2.c(frameLayout, null, false));
        rn0Var.b(nm.M(40.0f), true);
        rn0Var.K = ex7.w3;
        frameLayout.setBackground(rn0Var);
        this.b.addView(frameLayout, euh.e(-1, -2, 80));
        getContext();
        ib4 ib4Var = new ib4(3, false);
        this.U1 = ib4Var;
        ib4Var.O = new ts0(this, (byte) 17);
        this.m1.setPadding(nm.M(9.0f) + this.v0, 0, nm.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(ib4Var);
        this.m1.setOnItemClickListener(new c99(this, (byte) 7));
        this.m1.l(new xd7(this, (byte) 23));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        this.a2.O(true);
        ex7.f(this.a).b(this, ex7.M3);
        U0();
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new ps8(this, (byte) 20), this.K0);
        this.a2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(nm.M(9.0f) + this.b2.a + this.v0, 0, nm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        ex5 ex5Var = this.b2;
        int i = ex5Var.a;
        int i2 = this.v0;
        int i3 = ex5Var.c + i2;
        int i4 = ex5Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean V0() {
        ch9 ch9Var = this.m1;
        if (ch9Var != null && ch9Var.K) {
            for (int i = 0; i < ch9Var.getChildCount(); i++) {
                if (ch9Var.getChildAt(i) instanceof lp4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // dz0
    public final b4g W(b4g b4gVar) {
        this.b2 = nm.J0(b4gVar, false);
        U0();
        return b4g.b;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if (i != ex7.M3 || (f8fVar = this.a2) == null) {
            return;
        }
        f8fVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.M3);
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            a75 a75Var = this.Y1;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.X5, this.K0));
            }
            a75 a75Var2 = this.Z1;
            if (a75Var2 != null) {
                a75Var2.a(yle.u0(yle.U6, this.K0));
            }
            int u0 = yle.u0(yle.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
