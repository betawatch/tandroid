// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class laa extends d01 implements uv7 {
    public final hb4 R1;
    public final v61 S1;
    public final wdb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public o4f X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public laa(e eVar, long j, int i, wt7 wt7Var) {
        super(r2, eVar, new c01(r3));
        Activity parentActivity = eVar.getParentActivity();
        c01 c01Var = new c01();
        c01Var.a = false;
        c01Var.c = false;
        c01Var.f = 2;
        c01Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        wdb z = gj7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = nm.M(12.0f);
        D();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        cke.h(aje.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, nqh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        cke.h(aje.X6, this.K0, view);
        frameLayout.addView(view, nqh.a(-1.0f, 1.0f / nm.p, 55));
        v61 v61Var = new v61(this.K0, getContext(), true);
        this.S1 = v61Var;
        v61Var.i(ki6.M0(2131744251, null), false, true);
        v61Var.setEnabled(false);
        v61Var.setOnClickListener(new zx8(this, wt7Var, (byte) 12));
        frameLayout.addView(v61Var, nqh.d(-1, 48.0f, yv7.D1, 10.0f, (1.0f / nm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        hb4 hb4Var = new hb4(i, false);
        this.R1 = hb4Var;
        hb4Var.O = new ts0(this, (byte) 18);
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(hb4Var);
        this.m1.setOnItemClickListener(new i79(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new tb9(this, (byte) 29));
        this.m1.setOnScrollListener(new rc7(this, (byte) 24));
        this.X1.O(true);
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 21), this.K0);
        this.X1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131744251, null);
    }

    public final void U0() {
        hb4 hb4Var = this.R1;
        int K0 = hb4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(hb4Var.M0() - K0) + 1;
        wdb wdbVar = this.T1;
        if (wdbVar != null) {
            int i = K0 + abs;
            int i2 = wdbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                wdbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        d3f G;
        o4f o4fVar = this.X1;
        if (o4fVar == null || i == 0 || (G = o4fVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            int j1 = xa7Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((xqa) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), xa7Var.l);
                G.e = true;
                ((xqa) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            v61 v61Var = this.S1;
            v61Var.setEnabled(z);
            v61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G5 && ((wdb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        yv7.f(this.a).b(this, yv7.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        yv7.f(this.a).n(this, yv7.G5);
    }
}
