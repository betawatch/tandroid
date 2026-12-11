// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aaa extends wz0 implements nu7 {
    public final y94 O1;
    public final l61 P1;
    public final feb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public rhc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aaa(e eVar, long j, int i, qs7 qs7Var) {
        super(r2, eVar, new vz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.a = false;
        vz0Var.c = false;
        vz0Var.f = 2;
        vz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        feb z = li7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = am.M(12.0f);
        F();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        hxb.h(jwb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, b1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        hxb.h(jwb.d7, this.H0, view);
        frameLayout.addView(view, b1f.a(-1.0f, 1.0f / am.p, 55));
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.P1 = l61Var;
        l61Var.i(jh6.M0(2131744374, null), false, true);
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new gx8(this, qs7Var, (byte) 12));
        frameLayout.addView(l61Var, b1f.d(-1, 48.0f, ru7.D1, 10.0f, (1.0f / am.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        y94 y94Var = new y94(i, false);
        this.O1 = y94Var;
        y94Var.O = new js1(this, (byte) 16);
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(y94Var);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 7));
        this.j1.setOnItemLongClickListener(new hj9(this, (byte) 26));
        this.j1.setOnScrollListener(new ao7(this, (byte) 21));
        this.U1.O(true);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, false, new cq8(this, (byte) 21), this.H0);
        this.U1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return jh6.M0(2131744374, null);
    }

    public final void T0() {
        y94 y94Var = this.O1;
        int K0 = y94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(y94Var.M0() - K0) + 1;
        feb febVar = this.Q1;
        if (febVar != null) {
            int i = K0 + abs;
            int i2 = febVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                febVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        ggc G;
        rhc rhcVar = this.U1;
        if (rhcVar == null || i == 0 || (G = rhcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof ca7) {
            ca7 ca7Var = (ca7) obj;
            int f1 = ca7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((hra) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), ca7Var.l);
                G.e = true;
                ((hra) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            l61 l61Var = this.P1;
            l61Var.setEnabled(z);
            l61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.C5 && ((feb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        ru7.f(this.a).b(this, ru7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        ru7.f(this.a).n(this, ru7.C5);
    }
}
