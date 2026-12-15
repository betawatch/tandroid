// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iba extends wz0 implements nv7 {
    public final oa4 O1;
    public final o61 P1;
    public final ufb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public rjc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iba(e eVar, long j, int i, qt7 qt7Var) {
        super(r2, eVar, new vz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.a = false;
        vz0Var.c = false;
        vz0Var.f = 2;
        vz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        ufb z = lj7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = bm.M(12.0f);
        G();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        ezb.h(cyb.b5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, h3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        ezb.h(cyb.X6, this.H0, view);
        frameLayout.addView(view, h3f.a(-1.0f, 1.0f / bm.p, 55));
        o61 o61Var = new o61(this.H0, getContext(), true);
        this.P1 = o61Var;
        o61Var.i(hi6.M0(2131744358, null), false, true);
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new ky8(this, qt7Var, (byte) 12));
        frameLayout.addView(o61Var, h3f.d(-1, 48.0f, rv7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        oa4 oa4Var = new oa4(i, false);
        this.O1 = oa4Var;
        oa4Var.O = new is1(this, (byte) 16);
        dg9 dg9Var = this.j1;
        int i3 = this.s0;
        dg9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(oa4Var);
        this.j1.setOnItemClickListener(new gc9(this, (byte) 7));
        this.j1.setOnItemLongClickListener(new tn9(this, (byte) 25));
        this.j1.setOnScrollListener(new zo7(this, (byte) 21));
        this.U1.O(true);
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, false, new fr8(this, (byte) 21), this.H0);
        this.U1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return hi6.M0(2131744358, null);
    }

    public final void T0() {
        oa4 oa4Var = this.O1;
        int K0 = oa4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(oa4Var.M0() - K0) + 1;
        ufb ufbVar = this.Q1;
        if (ufbVar != null) {
            int i = K0 + abs;
            int i2 = ufbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                ufbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        gic G;
        rjc rjcVar = this.U1;
        if (rjcVar == null || i == 0 || (G = rjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof ab7) {
            ab7 ab7Var = (ab7) obj;
            int f1 = ab7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((tsa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), ab7Var.l);
                G.e = true;
                ((tsa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            o61 o61Var = this.P1;
            o61Var.setEnabled(z);
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.C5 && ((ufb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        rv7.f(this.a).b(this, rv7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        rv7.f(this.a).n(this, rv7.C5);
    }
}
