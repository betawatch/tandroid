// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oja extends e11 implements m28 {
    public final ve4 R1;
    public final y71 S1;
    public final gob T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public kce X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oja(e eVar, long j, int i, o08 o08Var) {
        super(r2, eVar, new d11(r3));
        Activity parentActivity = eVar.getParentActivity();
        d11 d11Var = new d11();
        d11Var.a = false;
        d11Var.c = false;
        d11Var.f = 2;
        d11Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        gob z = wp7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = an.M(12.0f);
        D();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        hrd.h(fqd.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, hyg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        hrd.h(fqd.X6, this.K0, view);
        frameLayout.addView(view, hyg.a(-1.0f, 1.0f / an.p, 55));
        y71 y71Var = new y71(this.K0, getContext(), true);
        this.S1 = y71Var;
        y71Var.i(oo6.M0(2131744251, null), false, true);
        y71Var.setEnabled(false);
        y71Var.setOnClickListener(new o59(this, o08Var, (byte) 12));
        frameLayout.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, 10.0f, (1.0f / an.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        ve4 ve4Var = new ve4(i, false);
        this.R1 = ve4Var;
        ve4Var.O = new rt0(this, (byte) 17);
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(ve4Var);
        this.m1.setOnItemClickListener(new if9(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new uj9(this, (byte) 29));
        this.m1.setOnScrollListener(new nj7(this, (byte) 22));
        this.X1.O(true);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new hy8(this, (byte) 21), this.K0);
        this.X1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131744251, null);
    }

    public final void U0() {
        ve4 ve4Var = this.R1;
        int K0 = ve4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ve4Var.M0() - K0) + 1;
        gob gobVar = this.T1;
        if (gobVar != null) {
            int i = K0 + abs;
            int i2 = gobVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                gobVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        zae G;
        kce kceVar = this.X1;
        if (kceVar == null || i == 0 || (G = kceVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof hh7) {
            hh7 hh7Var = (hh7) obj;
            int i1 = hh7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((w0b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), hh7Var.l);
                G.e = true;
                ((w0b) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            y71 y71Var = this.S1;
            y71Var.setEnabled(z);
            y71Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.G5 && ((gob) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        q28.f(this.a).b(this, q28.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        q28.f(this.a).n(this, q28.G5);
    }
}
