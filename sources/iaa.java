// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iaa extends wz0 implements zu7 {
    public final z94 O1;
    public final l61 P1;
    public final keb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public bic U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iaa(e eVar, long j, int i, dt7 dt7Var) {
        super(r2, eVar, new vz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.a = false;
        vz0Var.c = false;
        vz0Var.f = 2;
        vz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        keb z = xi7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = bm.M(12.0f);
        G();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        lxb.h(nwb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, k1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        lxb.h(nwb.d7, this.H0, view);
        frameLayout.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 55));
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.P1 = l61Var;
        l61Var.i(kh6.M0(2131744388, null), false, true);
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new px8(this, dt7Var, (byte) 13));
        frameLayout.addView(l61Var, k1f.d(-1, 48.0f, dv7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        z94 z94Var = new z94(i, false);
        this.O1 = z94Var;
        z94Var.O = new ls1(this, (byte) 16);
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(z94Var);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 7));
        this.j1.setOnItemLongClickListener(new qj9(this, (byte) 25));
        this.j1.setOnScrollListener(new no7(this, (byte) 21));
        this.U1.O(true);
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new mq8(this, (byte) 21), this.H0);
        this.U1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return kh6.M0(2131744388, null);
    }

    public final void T0() {
        z94 z94Var = this.O1;
        int K0 = z94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(z94Var.M0() - K0) + 1;
        keb kebVar = this.Q1;
        if (kebVar != null) {
            int i = K0 + abs;
            int i2 = kebVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                kebVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        sgc G;
        bic bicVar = this.U1;
        if (bicVar == null || i == 0 || (G = bicVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof pa7) {
            pa7 pa7Var = (pa7) obj;
            int f1 = pa7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((ora) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), pa7Var.l);
                G.e = true;
                ((ora) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            l61 l61Var = this.P1;
            l61Var.setEnabled(z);
            l61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.C5 && ((keb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        dv7.f(this.a).b(this, dv7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        dv7.f(this.a).n(this, dv7.C5);
    }
}
