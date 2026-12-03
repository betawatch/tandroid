// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u7a extends lz0 implements zr7 {
    public final r94 O1;
    public final a61 P1;
    public final pbb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public kfc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u7a(e eVar, long j, int i, jy7 jy7Var) {
        super(r2, eVar, new kz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        kz0 kz0Var = new kz0();
        kz0Var.a = false;
        kz0Var.c = false;
        kz0Var.f = 2;
        kz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        pbb z = yg7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = ol.M(12.0f);
        F();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        uub.h(wtb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, sye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        uub.h(wtb.d7, this.H0, view);
        frameLayout.addView(view, sye.a(-1.0f, 1.0f / ol.p, 55));
        a61 a61Var = new a61(this.H0, getContext(), true);
        this.P1 = a61Var;
        a61Var.i(of6.M0(2131744441, null), false, true);
        a61Var.setEnabled(false);
        a61Var.setOnClickListener(new v29(this, jy7Var, (byte) 10));
        frameLayout.addView(a61Var, sye.d(-1, 48.0f, ds7.D1, 10.0f, (1.0f / ol.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        r94 r94Var = new r94(i, false);
        this.O1 = r94Var;
        r94Var.O = new as1(this, (byte) 16);
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(r94Var);
        this.j1.setOnItemClickListener(new c99(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new ik9(this, (byte) 24));
        this.j1.setOnScrollListener(new lu7(this, (byte) 19));
        this.U1.O(true);
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, false, new qn8(this, (byte) 20), this.H0);
        this.U1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return of6.M0(2131744441, null);
    }

    public final void T0() {
        r94 r94Var = this.O1;
        int K0 = r94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(r94Var.M0() - K0) + 1;
        pbb pbbVar = this.Q1;
        if (pbbVar != null) {
            int i = K0 + abs;
            int i2 = pbbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                pbbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        bec G;
        kfc kfcVar = this.U1;
        if (kfcVar == null || i == 0 || (G = kfcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            int e1 = s87Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((xoa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), s87Var.l);
                G.e = true;
                ((xoa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            a61 a61Var = this.P1;
            a61Var.setEnabled(z);
            a61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.A5 && ((pbb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        ds7.f(this.a).b(this, ds7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        ds7.f(this.a).n(this, ds7.A5);
    }
}
