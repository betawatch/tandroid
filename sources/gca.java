// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gca extends d01 implements ax7 {
    public final ib4 R1;
    public final w61 S1;
    public final pfb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public f8f X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gca(e eVar, long j, int i, bv7 bv7Var) {
        super(r2, eVar, new c01(r3));
        Activity parentActivity = eVar.getParentActivity();
        c01 c01Var = new c01();
        c01Var.a = false;
        c01Var.c = false;
        c01Var.f = 2;
        c01Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        pfb z = mk7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = nm.M(12.0f);
        D();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        ane.h(yle.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, euh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        ane.h(yle.X6, this.K0, view);
        frameLayout.addView(view, euh.a(-1.0f, 1.0f / nm.p, 55));
        w61 w61Var = new w61(this.K0, getContext(), true);
        this.S1 = w61Var;
        w61Var.i(fj6.M0(2131744218, null), false, true);
        w61Var.setEnabled(false);
        w61Var.setOnClickListener(new rz8(this, bv7Var, (byte) 12));
        frameLayout.addView(w61Var, euh.d(-1, 48.0f, ex7.D1, 10.0f, (1.0f / nm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        ib4 ib4Var = new ib4(i, false);
        this.R1 = ib4Var;
        ib4Var.O = new ts0(this, (byte) 18);
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(ib4Var);
        this.m1.setOnItemClickListener(new c99(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new w6a(this, (byte) 3));
        this.m1.setOnScrollListener(new xd7(this, (byte) 24));
        this.X1.O(true);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new ps8(this, (byte) 21), this.K0);
        this.X1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131744218, null);
    }

    public final void U0() {
        ib4 ib4Var = this.R1;
        int K0 = ib4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ib4Var.M0() - K0) + 1;
        pfb pfbVar = this.T1;
        if (pfbVar != null) {
            int i = K0 + abs;
            int i2 = pfbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                pfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        v6f G;
        f8f f8fVar = this.X1;
        if (f8fVar == null || i == 0 || (G = f8fVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            int j1 = dc7Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((qsa) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), dc7Var.l);
                G.e = true;
                ((qsa) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            w61 w61Var = this.S1;
            w61Var.setEnabled(z);
            w61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G5 && ((pfb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        ex7.f(this.a).b(this, ex7.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        ex7.f(this.a).n(this, ex7.G5);
    }
}
