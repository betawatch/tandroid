// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tka extends k11 implements f38 {
    public final int R1;
    public final pgb S1;
    public final HashSet T1;
    public final df4 U1;
    public final FrameLayout V1;
    public final f81 W1;
    public g76 X1;
    public final hb5 Y1;
    public final hb5 Z1;
    public suc a2;
    public b36 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tka(e eVar, long j, int i, l91 l91Var) {
        super(r3, eVar, new j11(r4));
        Activity parentActivity = eVar.getParentActivity();
        j11 j11Var = new j11();
        j11Var.f = 2;
        j11Var.b = 3;
        j11Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = b36.e;
        Context context = getContext();
        hb5 hb5Var = new hb5();
        this.Y1 = hb5Var;
        hb5Var.a(l8c.u0(l8c.X5, this.K0));
        ko0 ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        hb5 hb5Var2 = new hb5();
        this.Z1 = hb5Var2;
        int i2 = l8c.U6;
        hb5Var2.a(l8c.u0(i2, this.K0));
        ko0 ko0Var2 = new ko0(hb5Var2, hb5Var2, hb5Var2);
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        o0(l8c.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new pgb(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new ska(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        f81 f81Var = new f81(this.K0, getContext(), true);
        this.W1 = f81Var;
        f81Var.i(xo6.M0(2131750129, null), false, true);
        f81Var.setEnabled(false);
        f81Var.setStateListAnimator(null);
        f81Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(f81Var, mgf.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new s69(this, l91Var, (byte) 10));
        io0 c = ko0Var.c(frameLayout2, null, false);
        c.q(fie.j(this.K0));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        frameLayout2.setBackground(c);
        anf.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, mgf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ro0 ro0Var = new ro0(ko0Var2.c(frameLayout, null, false));
        ro0Var.b(cn.M(40.0f), true);
        ro0Var.K = j38.w3;
        frameLayout.setBackground(ro0Var);
        this.b.addView(frameLayout, mgf.e(-1, -2, 80));
        getContext();
        df4 df4Var = new df4(3, false);
        this.U1 = df4Var;
        df4Var.O = new wt0(this, (byte) 16);
        this.m1.setPadding(cn.M(9.0f) + this.v0, 0, cn.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(df4Var);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 7));
        this.m1.l(new lk7(this, (byte) 21));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        this.a2.O(true);
        j38.f(this.a).b(this, j38.M3);
        U0();
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new mz8(this, (byte) 20), this.K0);
        this.a2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(2131750128, null);
    }

    public final void U0() {
        this.m1.setPadding(cn.M(9.0f) + this.b2.a + this.v0, 0, cn.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        b36 b36Var = this.b2;
        int i = b36Var.a;
        int i2 = this.v0;
        int i3 = b36Var.c + i2;
        int i4 = b36Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // i01
    public final rqd V(rqd rqdVar) {
        this.b2 = cn.J0(rqdVar, false);
        U0();
        return rqd.b;
    }

    public final boolean V0() {
        uo9 uo9Var = this.m1;
        if (uo9Var != null && uo9Var.K) {
            for (int i = 0; i < uo9Var.getChildCount(); i++) {
                if (uo9Var.getChildAt(i) instanceof pt4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i != j38.M3 || (sucVar = this.a2) == null) {
            return;
        }
        sucVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        j38.f(this.a).n(this, j38.M3);
        super.dismiss();
    }

    @Override // i01
    public final void l0() {
        super.l0();
        try {
            hb5 hb5Var = this.Y1;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.X5, this.K0));
            }
            hb5 hb5Var2 = this.Z1;
            if (hb5Var2 != null) {
                hb5Var2.a(l8c.u0(l8c.U6, this.K0));
            }
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            o0(u0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
