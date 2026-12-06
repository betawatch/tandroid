// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n9a extends rz0 implements ut7 {
    public final v94 O1;
    public final g61 P1;
    public final odb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public hhc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n9a(e eVar, long j, int i, vr7 vr7Var) {
        super(r2, eVar, new qz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        qz0 qz0Var = new qz0();
        qz0Var.a = false;
        qz0Var.c = false;
        qz0Var.f = 2;
        qz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        odb z = qh7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = ul.M(12.0f);
        F();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        qwb.h(svb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, n0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        qwb.h(svb.d7, this.H0, view);
        frameLayout.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 55));
        g61 g61Var = new g61(this.H0, getContext(), true);
        this.P1 = g61Var;
        g61Var.i(fg6.M0(2131744397, null), false, true);
        g61Var.setEnabled(false);
        g61Var.setOnClickListener(new x39(this, vr7Var, (byte) 11));
        frameLayout.addView(g61Var, n0f.d(-1, 48.0f, yt7.D1, 10.0f, (1.0f / ul.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        v94 v94Var = new v94(i, false);
        this.O1 = v94Var;
        v94Var.O = new gs1(this, (byte) 16);
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(v94Var);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new am9(this, (byte) 24));
        this.j1.setOnScrollListener(new wr7(this, (byte) 20));
        this.U1.O(true);
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new hp8(this, (byte) 21), this.H0);
        this.U1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        return fg6.M0(2131744397, null);
    }

    public final void T0() {
        v94 v94Var = this.O1;
        int K0 = v94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(v94Var.M0() - K0) + 1;
        odb odbVar = this.Q1;
        if (odbVar != null) {
            int i = K0 + abs;
            int i2 = odbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                odbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        yfc G;
        hhc hhcVar = this.U1;
        if (hhcVar == null || i == 0 || (G = hhcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof k97) {
            k97 k97Var = (k97) obj;
            int f1 = k97Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((sqa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), k97Var.l);
                G.e = true;
                ((sqa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            g61 g61Var = this.P1;
            g61Var.setEnabled(z);
            g61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.C5 && ((odb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        yt7.f(this.a).b(this, yt7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        yt7.f(this.a).n(this, yt7.C5);
    }
}
