// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s4a extends oy0 implements ap7 {
    public final int S1;
    public final nza T1;
    public final HashSet U1;
    public final z74 V1;
    public final FrameLayout W1;
    public final d51 X1;
    public gv5 Y1;
    public final l05 Z1;
    public final l05 a2;
    public ccc b2;
    public lr5 c2;
    public boolean d2;
    public int e2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s4a(e eVar, long j, int i, j61 j61Var) {
        super(r3, eVar, new ny0(r4));
        Activity parentActivity = eVar.getParentActivity();
        ny0 ny0Var = new ny0();
        ny0Var.f = 2;
        ny0Var.b = 3;
        ny0Var.g = eVar.getResourceProvider();
        this.U1 = new HashSet();
        this.c2 = lr5.e;
        Context context = getContext();
        l05 l05Var = new l05();
        this.Z1 = l05Var;
        l05Var.a(pqb.v0(pqb.d6, this.J0));
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        l05 l05Var2 = new l05();
        this.a2 = l05Var2;
        int i2 = pqb.a7;
        l05Var2.a(pqb.v0(i2, this.J0));
        ll0 ll0Var2 = new ll0(l05Var2, l05Var2, l05Var2);
        this.F1 = false;
        this.E1 = gl.M(12.0f);
        s0(pqb.v0(i2, this.J0));
        U0();
        this.S1 = i;
        this.T1 = new nza(this.a, j, true);
        this.o1.setActionBarMenuOnItemClick(new r4a(this, this.o1.u().a(1, R.drawable.ic_ab_other), j));
        d51 d51Var = new d51(this.J0, getContext(), true);
        this.X1 = d51Var;
        d51Var.i(sc6.M0(2131750201, null), false, true);
        d51Var.setEnabled(false);
        d51Var.setStateListAnimator(null);
        d51Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        int i3 = this.u0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(d51Var, que.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new sz8(this, j61Var, (byte) 8));
        jl0 c = ll0Var.c(frameLayout2, null, false);
        c.q(awd.j(this.J0));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout2.setBackground(c);
        g1f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, que.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(ll0Var2.c(frameLayout, null, false));
        rl0Var.b(gl.M(40.0f), true);
        rl0Var.H = ep7.w3;
        frameLayout.setBackground(rl0Var);
        this.b.addView(frameLayout, que.e(-1, -2, 80));
        getContext();
        z74 z74Var = new z74(3, false);
        this.V1 = z74Var;
        z74Var.O = new cr1(this, (byte) 15);
        this.n1.setPadding(gl.M(9.0f) + this.u0, 0, gl.M(9.0f) + this.u0, 0);
        this.n1.setClipToPadding(false);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.setLayoutManager(z74Var);
        this.n1.setOnItemClickListener(new b69(this, (byte) 5));
        this.n1.j(new cb8(this, (byte) 17));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        this.b2.O(true);
        ep7.f(this.a).b(this, ep7.I3);
        Z0();
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 18), this.J0);
        this.b2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(2131750200, null);
    }

    @Override // nx0
    public final i5d Y(i5d i5dVar) {
        this.c2 = gl.I0(i5dVar, false);
        Z0();
        return i5d.b;
    }

    public final void Z0() {
        this.n1.setPadding(gl.M(9.0f) + this.c2.a + this.u0, 0, gl.M(9.0f) + this.c2.c + this.u0, this.c2.d);
        lr5 lr5Var = this.c2;
        int i = lr5Var.a;
        int i2 = this.u0;
        int i3 = lr5Var.c + i2;
        int i4 = lr5Var.d;
        this.W1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean a1() {
        l99 l99Var = this.n1;
        if (l99Var != null && l99Var.H) {
            for (int i = 0; i < l99Var.getChildCount(); i++) {
                if (l99Var.getChildAt(i) instanceof pl4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i != ep7.I3 || (cccVar = this.b2) == null) {
            return;
        }
        cccVar.O(true);
        if (a1()) {
            this.T1.a();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        ep7.f(this.a).n(this, ep7.I3);
        super.dismiss();
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        try {
            l05 l05Var = this.Z1;
            if (l05Var != null) {
                l05Var.a(pqb.v0(pqb.d6, this.J0));
            }
            l05 l05Var2 = this.a2;
            if (l05Var2 != null) {
                l05Var2.a(pqb.v0(pqb.a7, this.J0));
            }
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (this.d2 && v0 == this.e2) {
                return;
            }
            this.d2 = true;
            this.e2 = v0;
            s0(v0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
