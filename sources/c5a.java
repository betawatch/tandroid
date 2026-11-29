// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c5a extends nz0 implements kp7 {
    public final t84 S1;
    public final c61 T1;
    public final s8b U1;
    public final HashMap V1;
    public final int W1;
    public int X1;
    public ncc Y1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c5a(e eVar, long j, int i, rv7 rv7Var) {
        super(r2, eVar, new mz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        mz0 mz0Var = new mz0();
        mz0Var.a = false;
        mz0Var.c = false;
        mz0Var.f = 2;
        mz0Var.g = eVar.getResourceProvider();
        this.V1 = new HashMap();
        this.W1 = i;
        s8b z = ye7.t1(eVar.getCurrentAccount()).P1().z(1, -1, j, true);
        this.U1 = z;
        z.p(30, false);
        this.E1 = hm.L(12.0f);
        J();
        U0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        asb.h(brb.h5, this.J0, frameLayout);
        int i2 = this.u0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, dve.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        asb.h(brb.d7, this.J0, view);
        frameLayout.addView(view, dve.a(-1.0f, 1.0f / hm.p, 55));
        c61 c61Var = new c61(this.J0, getContext(), true);
        this.T1 = c61Var;
        c61Var.i(nd6.M0(2131744423, null), false, true);
        c61Var.setEnabled(false);
        c61Var.setOnClickListener(new y09(this, rv7Var, (byte) 9));
        frameLayout.addView(c61Var, dve.d(-1, 48.0f, op7.D1, 10.0f, (1.0f / hm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        t84 t84Var = new t84(i, false);
        this.S1 = t84Var;
        t84Var.O = new as1(this, (byte) 16);
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, 0);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.setLayoutManager(t84Var);
        this.n1.setOnItemClickListener(new u59(this, (byte) 7));
        this.n1.setOnItemLongClickListener(new y89(this, (byte) 27));
        this.n1.setOnScrollListener(new ur7(this, (byte) 18));
        this.Y1.O(true);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 19), this.J0);
        this.Y1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131744423, null);
    }

    public final void Z0() {
        t84 t84Var = this.S1;
        int K0 = t84Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(t84Var.M0() - K0) + 1;
        s8b s8bVar = this.U1;
        if (s8bVar != null) {
            int i = K0 + abs;
            int i2 = s8bVar.i();
            int i3 = this.W1;
            if (i > i2 - i3) {
                s8bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean a1(int i, View view) {
        ebc G;
        ncc nccVar = this.Y1;
        if (nccVar == null || i == 0 || (G = nccVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof s67) {
            s67 s67Var = (s67) obj;
            int e1 = s67Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.V1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((dma) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), s67Var.l);
                G.e = true;
                ((dma) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            c61 c61Var = this.T1;
            c61Var.setEnabled(z);
            c61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.A5 && ((s8b) objArr[0]) == this.U1) {
            this.Y1.O(false);
            Z0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = this.U1.o();
        op7.f(this.a).b(this, op7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.z(this.X1);
        op7.f(this.a).n(this, op7.A5);
    }
}
