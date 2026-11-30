// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c6a extends oy0 implements hq7 {
    public final b84 S1;
    public final d51 T1;
    public final s9b U1;
    public final HashMap V1;
    public final int W1;
    public int X1;
    public jdc Y1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c6a(e eVar, long j, int i, pw7 pw7Var) {
        super(r2, eVar, new ny0(r3));
        Activity parentActivity = eVar.getParentActivity();
        ny0 ny0Var = new ny0();
        ny0Var.a = false;
        ny0Var.c = false;
        ny0Var.f = 2;
        ny0Var.g = eVar.getResourceProvider();
        this.V1 = new HashMap();
        this.W1 = i;
        s9b z = ef7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.U1 = z;
        z.p(30, false);
        this.E1 = hl.M(12.0f);
        J();
        U0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        vsb.h(xrb.h5, this.J0, frameLayout);
        int i2 = this.u0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, rwe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        vsb.h(xrb.d7, this.J0, view);
        frameLayout.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 55));
        d51 d51Var = new d51(this.J0, getContext(), true);
        this.T1 = d51Var;
        d51Var.i(xd6.M0(2131744447, null), false, true);
        d51Var.setEnabled(false);
        d51Var.setOnClickListener(new b19(this, pw7Var, (byte) 10));
        frameLayout.addView(d51Var, rwe.d(-1, 48.0f, lq7.D1, 10.0f, (1.0f / hl.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        b84 b84Var = new b84(i, false);
        this.S1 = b84Var;
        b84Var.O = new cr1(this, (byte) 16);
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, 0);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.setLayoutManager(b84Var);
        this.n1.setOnItemClickListener(new h79(this, (byte) 6));
        this.n1.setOnItemLongClickListener(new pi9(this, (byte) 24));
        this.n1.setOnScrollListener(new jc8(this, (byte) 18));
        this.Y1.O(true);
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new wl8(this, (byte) 20), this.J0);
        this.Y1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return xd6.M0(2131744447, null);
    }

    public final void Z0() {
        b84 b84Var = this.S1;
        int K0 = b84Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(b84Var.M0() - K0) + 1;
        s9b s9bVar = this.U1;
        if (s9bVar != null) {
            int i = K0 + abs;
            int i2 = s9bVar.i();
            int i3 = this.W1;
            if (i > i2 - i3) {
                s9bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean a1(int i, View view) {
        acc G;
        jdc jdcVar = this.Y1;
        if (jdcVar == null || i == 0 || (G = jdcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            int e1 = a77Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.V1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((cna) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), a77Var.l);
                G.e = true;
                ((cna) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            d51 d51Var = this.T1;
            d51Var.setEnabled(z);
            d51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.A5 && ((s9b) objArr[0]) == this.U1) {
            this.Y1.O(false);
            Z0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = this.U1.o();
        lq7.f(this.a).b(this, lq7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.z(this.X1);
        lq7.f(this.a).n(this, lq7.A5);
    }
}
