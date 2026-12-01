// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f7a extends zy0 implements jr7 {
    public final x84 O1;
    public final o51 P1;
    public final wab Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public oec U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f7a(e eVar, long j, int i, tx7 tx7Var) {
        super(r2, eVar, new yy0(r3));
        Activity parentActivity = eVar.getParentActivity();
        yy0 yy0Var = new yy0();
        yy0Var.a = false;
        yy0Var.c = false;
        yy0Var.f = 2;
        yy0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        wab z = fg7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = gl.M(12.0f);
        G();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        aub.h(ctb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, uxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        aub.h(ctb.d7, this.H0, view);
        frameLayout.addView(view, uxe.a(-1.0f, 1.0f / gl.p, 55));
        o51 o51Var = new o51(this.H0, getContext(), true);
        this.P1 = o51Var;
        o51Var.i(ve6.M0(2131744447, null), false, true);
        o51Var.setEnabled(false);
        o51Var.setOnClickListener(new e29(this, tx7Var, (byte) 10));
        frameLayout.addView(o51Var, uxe.d(-1, 48.0f, nr7.D1, 10.0f, (1.0f / gl.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        x84 x84Var = new x84(i, false);
        this.O1 = x84Var;
        x84Var.O = new nr1(this, (byte) 16);
        tb9 tb9Var = this.j1;
        int i3 = this.s0;
        tb9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(x84Var);
        this.j1.setOnItemClickListener(new k89(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new fg9(this, (byte) 25));
        this.j1.setOnScrollListener(new vt7(this, (byte) 19));
        this.U1.O(true);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, false, new bn8(this, (byte) 20), this.H0);
        this.U1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ve6.M0(2131744447, null);
    }

    public final void T0() {
        x84 x84Var = this.O1;
        int K0 = x84Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(x84Var.M0() - K0) + 1;
        wab wabVar = this.Q1;
        if (wabVar != null) {
            int i = K0 + abs;
            int i2 = wabVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                wabVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        fdc G;
        oec oecVar = this.U1;
        if (oecVar == null || i == 0 || (G = oecVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof a87) {
            a87 a87Var = (a87) obj;
            int e1 = a87Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((ioa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), a87Var.l);
                G.e = true;
                ((ioa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            o51 o51Var = this.P1;
            o51Var.setEnabled(z);
            o51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.A5 && ((wab) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        nr7.f(this.a).b(this, nr7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        nr7.f(this.a).n(this, nr7.A5);
    }
}
