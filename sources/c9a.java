// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c9a extends mz0 implements nt7 {
    public final r94 O1;
    public final b61 P1;
    public final fdb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public ahc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c9a(e eVar, long j, int i, pr7 pr7Var) {
        super(r2, eVar, new lz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        lz0 lz0Var = new lz0();
        lz0Var.a = false;
        lz0Var.c = false;
        lz0Var.f = 2;
        lz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        fdb z = kh7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = pl.M(12.0f);
        F();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        jwb.h(lvb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, j0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        jwb.h(lvb.d7, this.H0, view);
        frameLayout.addView(view, j0f.a(-1.0f, 1.0f / pl.p, 55));
        b61 b61Var = new b61(this.H0, getContext(), true);
        this.P1 = b61Var;
        b61Var.i(ag6.M0(2131744396, null), false, true);
        b61Var.setEnabled(false);
        b61Var.setOnClickListener(new o39(this, pr7Var, (byte) 11));
        frameLayout.addView(b61Var, j0f.d(-1, 48.0f, rt7.D1, 10.0f, (1.0f / pl.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        r94 r94Var = new r94(i, false);
        this.O1 = r94Var;
        r94Var.O = new as1(this, (byte) 16);
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(r94Var);
        this.j1.setOnItemClickListener(new la9(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new pl9(this, (byte) 24));
        this.j1.setOnScrollListener(new qr7(this, (byte) 20));
        this.U1.O(true);
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, false, new zo8(this, (byte) 21), this.H0);
        this.U1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return ag6.M0(2131744396, null);
    }

    public final void T0() {
        r94 r94Var = this.O1;
        int K0 = r94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(r94Var.M0() - K0) + 1;
        fdb fdbVar = this.Q1;
        if (fdbVar != null) {
            int i = K0 + abs;
            int i2 = fdbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                fdbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        rfc G;
        ahc ahcVar = this.U1;
        if (ahcVar == null || i == 0 || (G = ahcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof e97) {
            e97 e97Var = (e97) obj;
            int f1 = e97Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((fqa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), e97Var.l);
                G.e = true;
                ((fqa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            b61 b61Var = this.P1;
            b61Var.setEnabled(z);
            b61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.C5 && ((fdb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        rt7.f(this.a).b(this, rt7.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        rt7.f(this.a).n(this, rt7.C5);
    }
}
