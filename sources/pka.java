// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pka extends e11 implements a38 {
    public final we4 R1;
    public final z71 S1;
    public final fpb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public wde X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pka(e eVar, long j, int i, c18 c18Var) {
        super(r2, eVar, new d11(r3));
        Activity parentActivity = eVar.getParentActivity();
        d11 d11Var = new d11();
        d11Var.a = false;
        d11Var.c = false;
        d11Var.f = 2;
        d11Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        fpb z = kq7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = an.M(12.0f);
        D();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        qsd.h(ord.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, tzg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        qsd.h(ord.X6, this.K0, view);
        frameLayout.addView(view, tzg.a(-1.0f, 1.0f / an.p, 55));
        z71 z71Var = new z71(this.K0, getContext(), true);
        this.S1 = z71Var;
        z71Var.i(qo6.M0(2131744251, null), false, true);
        z71Var.setEnabled(false);
        z71Var.setOnClickListener(new n69(this, c18Var, (byte) 12));
        frameLayout.addView(z71Var, tzg.d(-1, 48.0f, e38.D1, 10.0f, (1.0f / an.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        we4 we4Var = new we4(i, false);
        this.R1 = we4Var;
        we4Var.O = new rt0(this, (byte) 17);
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(we4Var);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new qha(this, (byte) 1));
        this.m1.setOnScrollListener(new bk7(this, (byte) 22));
        this.X1.O(true);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new hz8(this, (byte) 21), this.K0);
        this.X1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(2131744251, null);
    }

    public final void U0() {
        we4 we4Var = this.R1;
        int K0 = we4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(we4Var.M0() - K0) + 1;
        fpb fpbVar = this.T1;
        if (fpbVar != null) {
            int i = K0 + abs;
            int i2 = fpbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                fpbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        lce G;
        wde wdeVar = this.X1;
        if (wdeVar == null || i == 0 || (G = wdeVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof vh7) {
            vh7 vh7Var = (vh7) obj;
            int i1 = vh7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((v1b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), vh7Var.l);
                G.e = true;
                ((v1b) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            z71 z71Var = this.S1;
            z71Var.setEnabled(z);
            z71Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.G5 && ((fpb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        e38.f(this.a).b(this, e38.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        e38.f(this.a).n(this, e38.G5);
    }
}
