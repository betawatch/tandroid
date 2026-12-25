// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sja extends j11 implements r28 {
    public final int R1;
    public final qfb S1;
    public final HashSet T1;
    public final bf4 U1;
    public final FrameLayout V1;
    public final d81 W1;
    public d76 X1;
    public final fb5 Y1;
    public final fb5 Z1;
    public jtc a2;
    public x26 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sja(e eVar, long j, int i, j91 j91Var) {
        super(r3, eVar, new i11(r4));
        Activity parentActivity = eVar.getParentActivity();
        i11 i11Var = new i11();
        i11Var.f = 2;
        i11Var.b = 3;
        i11Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = x26.e;
        Context context = getContext();
        fb5 fb5Var = new fb5();
        this.Y1 = fb5Var;
        fb5Var.a(d7c.u0(d7c.X5, this.K0));
        jo0 jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
        fb5 fb5Var2 = new fb5();
        this.Z1 = fb5Var2;
        int i2 = d7c.U6;
        fb5Var2.a(d7c.u0(i2, this.K0));
        jo0 jo0Var2 = new jo0(fb5Var2, fb5Var2, fb5Var2);
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        o0(d7c.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new qfb(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new rja(this, this.n1.z().a(1, R.drawable.ic_ab_other), j));
        d81 d81Var = new d81(this.K0, getContext(), true);
        this.W1 = d81Var;
        d81Var.i(uo6.M0(2131750128, null), false, true);
        d81Var.setEnabled(false);
        d81Var.setStateListAnimator(null);
        d81Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(d81Var, eff.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new t59(this, j91Var, (byte) 10));
        ho0 c = jo0Var.c(frameLayout2, null, false);
        c.q(che.j(this.K0));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        frameLayout2.setBackground(c);
        slf.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, eff.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        qo0 qo0Var = new qo0(jo0Var2.c(frameLayout, null, false));
        qo0Var.b(cn.M(40.0f), true);
        qo0Var.K = v28.w3;
        frameLayout.setBackground(qo0Var);
        this.b.addView(frameLayout, eff.e(-1, -2, 80));
        getContext();
        bf4 bf4Var = new bf4(3, false);
        this.U1 = bf4Var;
        bf4Var.O = new vt0(this, (byte) 16);
        this.m1.setPadding(cn.M(9.0f) + this.v0, 0, cn.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(bf4Var);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 7));
        this.m1.l(new wj7(this, (byte) 21));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        this.a2.O(true);
        v28.f(this.a).b(this, v28.M3);
        U0();
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new my8(this, (byte) 20), this.K0);
        this.a2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return uo6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(cn.M(9.0f) + this.b2.a + this.v0, 0, cn.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        x26 x26Var = this.b2;
        int i = x26Var.a;
        int i2 = this.v0;
        int i3 = x26Var.c + i2;
        int i4 = x26Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // h01
    public final ipd V(ipd ipdVar) {
        this.b2 = cn.J0(ipdVar, false);
        U0();
        return ipd.b;
    }

    public final boolean V0() {
        un9 un9Var = this.m1;
        if (un9Var != null && un9Var.K) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                if (un9Var.getChildAt(i) instanceof nt4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i != v28.M3 || (jtcVar = this.a2) == null) {
            return;
        }
        jtcVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        v28.f(this.a).n(this, v28.M3);
        super.dismiss();
    }

    @Override // h01
    public final void l0() {
        super.l0();
        try {
            fb5 fb5Var = this.Y1;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.X5, this.K0));
            }
            fb5 fb5Var2 = this.Z1;
            if (fb5Var2 != null) {
                fb5Var2.a(d7c.u0(d7c.U6, this.K0));
            }
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            o0(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
