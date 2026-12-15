// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gl3 extends nv9 {
    public boolean T;
    public nm3 U;
    public final /* synthetic */ hm3 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ om3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl3(om3 om3Var, Context context, hm3 hm3Var, Context context2) {
        super(context);
        this.a0 = om3Var;
        this.V = hm3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new qo((int[]) null);
        this.N = true;
    }

    @Override // nv9
    public final void d(boolean z) {
        nm3 nm3Var = this.U;
        nm3Var.c.G = true;
        nm3Var.d.N(this.U.a, c());
        nm3 nm3Var2 = this.U;
        nm3Var2.d.H = false;
        nm3Var2.H.H = false;
        om3 om3Var = this.a0;
        om3Var.V4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.I1(null, 0.0f, z);
        om3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            om3Var.R = true;
            if (om3Var.O != 0.0f) {
                om3Var.S = true;
            }
            View view = om3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        vl3 vl3Var = om3Var.D0;
        if (vl3Var != null) {
            vl3Var.S();
        }
        om3Var.t5(false, true);
        om3Var.Z2();
        om3Var.r5();
    }

    @Override // nv9
    public final void e(boolean z) {
        l45 l45Var;
        int i;
        om3 om3Var = this.a0;
        om3Var.E = true;
        om3Var.F = z;
        this.V.requestLayout();
        nm3 nm3Var = om3Var.f0[0];
        this.U = nm3Var;
        if (nm3Var.G == null) {
            nm3Var.G = new el3(this.W, null);
            l45Var = ((e) om3Var).glassEngine;
            l45Var.b(this.U.G);
            this.U.G.setLayoutManager(new fl3(this, this.U));
            nm3 nm3Var2 = this.U;
            int i2 = this.U.s;
            int i3 = om3Var.Y2;
            boolean z2 = om3Var.n2;
            ArrayList arrayList = om3Var.K2;
            i = ((e) om3Var).currentAccount;
            nm3Var2.H = new ym3(om3Var, this.W, i2, i3, z2, arrayList, i, om3Var.H);
            nm3 nm3Var3 = this.U;
            ym3 ym3Var = nm3Var3.H;
            ym3Var.T = true;
            nm3Var3.G.setAdapter(ym3Var);
            nm3 nm3Var4 = this.U;
            nm3Var4.addView(nm3Var4.G);
        }
        if (!z) {
            om3Var.R = false;
            eh9 N = this.U.a.N((om3Var.y3() && this.U.s == 0) ? 1 : 0, false);
            om3Var.X4((N == null || N.a.getTop() < this.U.a.getPaddingTop()) ? -om3Var.q3() : 0.0f);
        }
        this.U.a.H0();
        nm3 nm3Var5 = this.U;
        ym3 ym3Var2 = nm3Var5.H;
        ym3Var2.h = nm3Var5.s;
        ym3Var2.f();
        nm3 nm3Var6 = this.U;
        nm3Var6.d.N(nm3Var6.a, false);
        nm3 nm3Var7 = this.U;
        nm3Var7.d.H = true;
        nm3Var7.H.H = true;
        nm3Var7.c.H = false;
        om3Var.V4(true, true);
        om3Var.B3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f = om3Var.O;
        if (z) {
            f = -f;
        }
        nm3 nm3Var8 = this.U;
        nm3Var8.a.I1(nm3Var8.G, f, false);
        this.U.a.setClipChildren(false);
        this.U.a.H0();
        om3Var.Z2();
        om3Var.r5();
    }

    @Override // nv9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        om3 om3Var = this.a0;
        aVar = ((e) om3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) om3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // nv9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        km3 km3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.T != z) {
            this.T = z;
        }
        om3 om3Var = this.a0;
        View view = om3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) om3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) om3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) om3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) om3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) om3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) om3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (om3Var.Y2 != 0 || om3Var.a3 != 0) {
            Paint paint = om3Var.h1;
            int i = cyb.X5;
            paint.setColor(hp2.f(f, om3Var.getThemedColor(i), om3Var.getThemedColor(i)));
        }
        nm3 nm3Var = this.U;
        if (nm3Var != null) {
            nm3Var.a.setOpenRightFragmentProgress(f);
        }
        om3Var.Y2();
        om3Var.d3();
        om3Var.Q2();
        om3Var.a3();
        nm3 nm3Var2 = om3Var.f0[0];
        if (nm3Var2 != null && (km3Var = nm3Var2.a) != null) {
            km3Var.requestLayout();
        }
        View view2 = om3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
