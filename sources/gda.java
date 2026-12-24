// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gda extends sz0 implements tw7 {
    public final ma4 O1;
    public final l61 P1;
    public final rhb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public jmc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gda(e eVar, long j, int i, wu7 wu7Var) {
        super(r2, eVar, new rz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        rz0 rz0Var = new rz0();
        rz0Var.a = false;
        rz0Var.c = false;
        rz0Var.f = 2;
        rz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        rhb z = pk7.u1(eVar.getCurrentAccount()).Q1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = bm.M(12.0f);
        F();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        r1c.h(p0c.b5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, n6f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        r1c.h(p0c.X6, this.H0, view);
        frameLayout.addView(view, n6f.a(-1.0f, 1.0f / bm.p, 55));
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.P1 = l61Var;
        l61Var.i(wi6.M0(2131744279, null), false, true);
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new b09(this, wu7Var, (byte) 12));
        frameLayout.addView(l61Var, n6f.d(-1, 48.0f, xw7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        ma4 ma4Var = new ma4(i, false);
        this.O1 = ma4Var;
        ma4Var.O = new es0(this, (byte) 17);
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(ma4Var);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 7));
        this.j1.setOnItemLongClickListener(new gh9(this, (byte) 28));
        this.j1.setOnScrollListener(new eq7(this, (byte) 21));
        this.U1.O(true);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ys8(this, (byte) 21), this.H0);
        this.U1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return wi6.M0(2131744279, null);
    }

    public final void U0() {
        ma4 ma4Var = this.O1;
        int K0 = ma4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ma4Var.M0() - K0) + 1;
        rhb rhbVar = this.Q1;
        if (rhbVar != null) {
            int i = K0 + abs;
            int i2 = rhbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                rhbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        ykc G;
        jmc jmcVar = this.U1;
        if (jmcVar == null || i == 0 || (G = jmcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof fc7) {
            fc7 fc7Var = (fc7) obj;
            int i1 = fc7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((nua) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), fc7Var.l);
                G.e = true;
                ((nua) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            l61 l61Var = this.P1;
            l61Var.setEnabled(z);
            l61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.F5 && ((rhb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        xw7.f(this.a).b(this, xw7.F5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        xw7.f(this.a).n(this, xw7.F5);
    }
}
