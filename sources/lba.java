// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lba extends wz0 implements qv7 {
    public final pa4 O1;
    public final o61 P1;
    public final xfb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public vjc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lba(e eVar, long j, int i, tt7 tt7Var) {
        super(r2, eVar, new vz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.a = false;
        vz0Var.c = false;
        vz0Var.f = 2;
        vz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        xfb z = oj7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = bm.M(12.0f);
        G();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        izb.h(gyb.b5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, l3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        izb.h(gyb.X6, this.H0, view);
        frameLayout.addView(view, l3f.a(-1.0f, 1.0f / bm.p, 55));
        o61 o61Var = new o61(this.H0, getContext(), true);
        this.P1 = o61Var;
        o61Var.i(ki6.M0(2131744358, null), false, true);
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new ny8(this, tt7Var, (byte) 12));
        frameLayout.addView(o61Var, l3f.d(-1, 48.0f, uv7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        pa4 pa4Var = new pa4(i, false);
        this.O1 = pa4Var;
        pa4Var.O = new is1(this, (byte) 16);
        gg9 gg9Var = this.j1;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(pa4Var);
        this.j1.setOnItemClickListener(new jc9(this, (byte) 7));
        this.j1.setOnItemLongClickListener(new wn9(this, (byte) 25));
        this.j1.setOnScrollListener(new cp7(this, (byte) 21));
        this.U1.O(true);
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new ir8(this, (byte) 21), this.H0);
        this.U1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131744358, null);
    }

    public final void T0() {
        pa4 pa4Var = this.O1;
        int K0 = pa4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(pa4Var.M0() - K0) + 1;
        xfb xfbVar = this.Q1;
        if (xfbVar != null) {
            int i = K0 + abs;
            int i2 = xfbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                xfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        kic G;
        vjc vjcVar = this.U1;
        if (vjcVar == null || i == 0 || (G = vjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof db7) {
            db7 db7Var = (db7) obj;
            int f1 = db7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((wsa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), db7Var.l);
                G.e = true;
                ((wsa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            o61 o61Var = this.P1;
            o61Var.setEnabled(z);
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.C5 && ((xfb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        uv7.f(this.a).b(this, uv7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        uv7.f(this.a).n(this, uv7.C5);
    }
}
