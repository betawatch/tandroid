// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kk3 extends bs9 {
    public boolean T;
    public rl3 U;
    public final /* synthetic */ ll3 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ sl3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(sl3 sl3Var, Context context, ll3 ll3Var, Context context2) {
        super(context);
        this.a0 = sl3Var;
        this.V = ll3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new co((int[]) null);
        this.N = true;
    }

    @Override // bs9
    public final void d(boolean z) {
        rl3 rl3Var = this.U;
        rl3Var.c.G = true;
        rl3Var.d.N(this.U.a, c());
        rl3 rl3Var2 = this.U;
        rl3Var2.d.H = false;
        rl3Var2.H.H = false;
        sl3 sl3Var = this.a0;
        sl3Var.U4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        sl3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            sl3Var.R = true;
            if (sl3Var.O != 0.0f) {
                sl3Var.S = true;
            }
            View view = sl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        zk3 zk3Var = sl3Var.D0;
        if (zk3Var != null) {
            zk3Var.R();
        }
        sl3Var.s5(false, true);
        sl3Var.Z2();
        sl3Var.q5();
    }

    @Override // bs9
    public final void e(boolean z) {
        f25 f25Var;
        int i;
        sl3 sl3Var = this.a0;
        sl3Var.E = true;
        sl3Var.F = z;
        this.V.requestLayout();
        rl3 rl3Var = sl3Var.f0[0];
        this.U = rl3Var;
        if (rl3Var.G == null) {
            rl3Var.G = new ik3(this.W, null);
            f25Var = ((e) sl3Var).glassEngine;
            f25Var.b(this.U.G);
            this.U.G.setLayoutManager(new jk3(this, this.U));
            rl3 rl3Var2 = this.U;
            int i2 = this.U.s;
            int i3 = sl3Var.Y2;
            boolean z2 = sl3Var.n2;
            ArrayList arrayList = sl3Var.K2;
            i = ((e) sl3Var).currentAccount;
            rl3Var2.H = new dm3(sl3Var, this.W, i2, i3, z2, arrayList, i, sl3Var.H);
            rl3 rl3Var3 = this.U;
            dm3 dm3Var = rl3Var3.H;
            dm3Var.T = true;
            rl3Var3.G.setAdapter(dm3Var);
            rl3 rl3Var4 = this.U;
            rl3Var4.addView(rl3Var4.G);
        }
        if (!z) {
            sl3Var.R = false;
            pd9 M = this.U.a.M((sl3Var.y3() && this.U.s == 0) ? 1 : 0, false);
            sl3Var.W4((M == null || M.a.getTop() < this.U.a.getPaddingTop()) ? -sl3Var.q3() : 0.0f);
        }
        this.U.a.G0();
        rl3 rl3Var5 = this.U;
        dm3 dm3Var2 = rl3Var5.H;
        dm3Var2.h = rl3Var5.s;
        dm3Var2.f();
        rl3 rl3Var6 = this.U;
        rl3Var6.d.N(rl3Var6.a, false);
        rl3 rl3Var7 = this.U;
        rl3Var7.d.H = true;
        rl3Var7.H.H = true;
        rl3Var7.c.H = false;
        sl3Var.U4(true, true);
        sl3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f = sl3Var.O;
        if (z) {
            f = -f;
        }
        rl3 rl3Var8 = this.U;
        rl3Var8.a.I1(rl3Var8.G, f, false);
        this.U.a.setClipChildren(false);
        this.U.a.G0();
        sl3Var.Z2();
        sl3Var.q5();
    }

    @Override // bs9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        sl3 sl3Var = this.a0;
        aVar = ((e) sl3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) sl3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // bs9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        ol3 ol3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.T != z) {
            this.T = z;
        }
        sl3 sl3Var = this.a0;
        View view = sl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) sl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) sl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) sl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) sl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) sl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) sl3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (sl3Var.Y2 != 0 || sl3Var.a3 != 0) {
            Paint paint = sl3Var.h1;
            int i = wtb.d6;
            paint.setColor(mo2.f(f, sl3Var.getThemedColor(i), sl3Var.getThemedColor(i)));
        }
        rl3 rl3Var = this.U;
        if (rl3Var != null) {
            rl3Var.a.setOpenRightFragmentProgress(f);
        }
        sl3Var.Y2();
        sl3Var.d3();
        sl3Var.Q2();
        sl3Var.a3();
        rl3 rl3Var2 = sl3Var.f0[0];
        if (rl3Var2 != null && (ol3Var = rl3Var2.a) != null) {
            ol3Var.requestLayout();
        }
        View view2 = sl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
