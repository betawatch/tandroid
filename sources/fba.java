// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fba extends wz0 implements kv7 {
    public final ma4 O1;
    public final o61 P1;
    public final rfb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public kjc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fba(e eVar, long j, int i, nt7 nt7Var) {
        super(r2, eVar, new vz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.a = false;
        vz0Var.c = false;
        vz0Var.f = 2;
        vz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        rfb z = ij7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = bm.M(12.0f);
        G();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        xyb.h(vxb.b5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, x2f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        xyb.h(vxb.X6, this.H0, view);
        frameLayout.addView(view, x2f.a(-1.0f, 1.0f / bm.p, 55));
        o61 o61Var = new o61(this.H0, getContext(), true);
        this.P1 = o61Var;
        o61Var.i(fi6.M0(2131744358, null), false, true);
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new gy8(this, nt7Var, (byte) 12));
        frameLayout.addView(o61Var, x2f.d(-1, 48.0f, ov7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        ma4 ma4Var = new ma4(i, false);
        this.O1 = ma4Var;
        ma4Var.O = new is1(this, (byte) 16);
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(ma4Var);
        this.j1.setOnItemClickListener(new dc9(this, (byte) 7));
        this.j1.setOnItemLongClickListener(new qn9(this, (byte) 25));
        this.j1.setOnScrollListener(new wo7(this, (byte) 21));
        this.U1.O(true);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, false, new cr8(this, (byte) 21), this.H0);
        this.U1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return fi6.M0(2131744358, null);
    }

    public final void T0() {
        ma4 ma4Var = this.O1;
        int K0 = ma4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ma4Var.M0() - K0) + 1;
        rfb rfbVar = this.Q1;
        if (rfbVar != null) {
            int i = K0 + abs;
            int i2 = rfbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                rfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        zhc G;
        kjc kjcVar = this.U1;
        if (kjcVar == null || i == 0 || (G = kjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            int f1 = xa7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((qsa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), xa7Var.l);
                G.e = true;
                ((qsa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            o61 o61Var = this.P1;
            o61Var.setEnabled(z);
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.C5 && ((rfb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        ov7.f(this.a).b(this, ov7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        ov7.f(this.a).n(this, ov7.C5);
    }
}
