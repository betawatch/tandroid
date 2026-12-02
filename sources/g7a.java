// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g7a extends zy0 implements kr7 {
    public final w84 O1;
    public final o51 P1;
    public final xab Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public qec U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g7a(e eVar, long j, int i, ux7 ux7Var) {
        super(r2, eVar, new yy0(r3));
        Activity parentActivity = eVar.getParentActivity();
        yy0 yy0Var = new yy0();
        yy0Var.a = false;
        yy0Var.c = false;
        yy0Var.f = 2;
        yy0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        xab z = fg7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = gl.M(12.0f);
        G();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        cub.h(etb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, vxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        cub.h(etb.d7, this.H0, view);
        frameLayout.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 55));
        o51 o51Var = new o51(this.H0, getContext(), true);
        this.P1 = o51Var;
        o51Var.i(ue6.M0(2131744442, null), false, true);
        o51Var.setEnabled(false);
        o51Var.setOnClickListener(new f29(this, ux7Var, (byte) 10));
        frameLayout.addView(o51Var, vxe.d(-1, 48.0f, or7.D1, 10.0f, (1.0f / gl.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        w84 w84Var = new w84(i, false);
        this.O1 = w84Var;
        w84Var.O = new nr1(this, (byte) 16);
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(w84Var);
        this.j1.setOnItemClickListener(new l89(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new tj9(this, (byte) 24));
        this.j1.setOnScrollListener(new wt7(this, (byte) 19));
        this.U1.O(true);
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new cn8(this, (byte) 20), this.H0);
        this.U1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ue6.M0(2131744442, null);
    }

    public final void T0() {
        w84 w84Var = this.O1;
        int K0 = w84Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(w84Var.M0() - K0) + 1;
        xab xabVar = this.Q1;
        if (xabVar != null) {
            int i = K0 + abs;
            int i2 = xabVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                xabVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        hdc G;
        qec qecVar = this.U1;
        if (qecVar == null || i == 0 || (G = qecVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            int e1 = z77Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((joa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), z77Var.l);
                G.e = true;
                ((joa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            o51 o51Var = this.P1;
            o51Var.setEnabled(z);
            o51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.A5 && ((xab) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        or7.f(this.a).b(this, or7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        or7.f(this.a).n(this, or7.A5);
    }
}
