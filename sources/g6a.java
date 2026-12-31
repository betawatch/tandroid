// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g6a extends sz0 implements ss7 {
    public final h94 R1;
    public final k61 S1;
    public final l8b T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public kgf X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g6a(e eVar, long j, int i, uq7 uq7Var) {
        super(r2, eVar, new rz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        rz0 rz0Var = new rz0();
        rz0Var.a = false;
        rz0Var.c = false;
        rz0Var.f = 2;
        rz0Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        l8b z = gg7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = pm.M(12.0f);
        D();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        bwe.h(ave.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, g2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        bwe.h(ave.X6, this.K0, view);
        frameLayout.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 55));
        k61 k61Var = new k61(this.K0, getContext(), true);
        this.S1 = k61Var;
        k61Var.i(rf6.M0(2131744216, null), false, true);
        k61Var.setEnabled(false);
        k61Var.setOnClickListener(new su8(this, uq7Var, (byte) 11));
        frameLayout.addView(k61Var, g2i.d(-1, 48.0f, ws7.D1, 10.0f, (1.0f / pm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        h94 h94Var = new h94(i, false);
        this.R1 = h94Var;
        h94Var.O = new rv(this, (byte) 20);
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(h94Var);
        this.m1.setOnItemClickListener(new t39(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new uv9(this, (byte) 5));
        this.m1.setOnScrollListener(new q87(this, (byte) 25));
        this.X1.O(true);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new un8(this, (byte) 21), this.K0);
        this.X1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131744216, null);
    }

    public final void U0() {
        h94 h94Var = this.R1;
        int K0 = h94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(h94Var.M0() - K0) + 1;
        l8b l8bVar = this.T1;
        if (l8bVar != null) {
            int i = K0 + abs;
            int i2 = l8bVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                l8bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        aff G;
        kgf kgfVar = this.X1;
        if (kgfVar == null || i == 0 || (G = kgfVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            int j1 = z77Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((wla) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), z77Var.l);
                G.e = true;
                ((wla) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            k61 k61Var = this.S1;
            k61Var.setEnabled(z);
            k61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G5 && ((l8b) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        ws7.f(this.a).b(this, ws7.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        ws7.f(this.a).n(this, ws7.G5);
    }
}
