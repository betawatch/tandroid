// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ui3 extends zo9 {
    public boolean T;
    public ck3 U;
    public final /* synthetic */ wj3 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ dk3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(dk3 dk3Var, Context context, wj3 wj3Var, Context context2) {
        super(context);
        this.a0 = dk3Var;
        this.V = wj3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new on(null);
        this.N = true;
    }

    @Override // zo9
    public final void d(boolean z) {
        ck3 ck3Var = this.U;
        ck3Var.c.G = true;
        ck3Var.d.N(this.U.a, c());
        ck3 ck3Var2 = this.U;
        ck3Var2.d.H = false;
        ck3Var2.H.H = false;
        dk3 dk3Var = this.a0;
        dk3Var.T4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.E1(null, 0.0f, z);
        dk3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            dk3Var.R = true;
            if (dk3Var.O != 0.0f) {
                dk3Var.S = true;
            }
            View view = dk3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        kj3 kj3Var = dk3Var.D0;
        if (kj3Var != null) {
            kj3Var.T();
        }
        dk3Var.r5(false, true);
        dk3Var.Y2();
        dk3Var.p5();
    }

    @Override // zo9
    public final void e(boolean z) {
        sz4 sz4Var;
        int i;
        dk3 dk3Var = this.a0;
        dk3Var.E = true;
        dk3Var.F = z;
        this.V.requestLayout();
        ck3 ck3Var = dk3Var.f0[0];
        this.U = ck3Var;
        if (ck3Var.G == null) {
            ck3Var.G = new si3(this.W, null);
            sz4Var = ((e) dk3Var).glassEngine;
            sz4Var.b(this.U.G);
            this.U.G.setLayoutManager(new ti3(this, this.U));
            ck3 ck3Var2 = this.U;
            int i2 = this.U.s;
            int i3 = dk3Var.Y2;
            boolean z2 = dk3Var.n2;
            ArrayList arrayList = dk3Var.K2;
            i = ((e) dk3Var).currentAccount;
            ck3Var2.H = new pk3(dk3Var, this.W, i2, i3, z2, arrayList, i, dk3Var.H);
            ck3 ck3Var3 = this.U;
            pk3 pk3Var = ck3Var3.H;
            pk3Var.T = true;
            ck3Var3.G.setAdapter(pk3Var);
            ck3 ck3Var4 = this.U;
            ck3Var4.addView(ck3Var4.G);
        }
        if (!z) {
            dk3Var.R = false;
            na9 M = this.U.a.M((dk3Var.x3() && this.U.s == 0) ? 1 : 0, false);
            dk3Var.V4((M == null || M.a.getTop() < this.U.a.getPaddingTop()) ? -dk3Var.p3() : 0.0f);
        }
        this.U.a.F0();
        ck3 ck3Var5 = this.U;
        pk3 pk3Var2 = ck3Var5.H;
        pk3Var2.h = ck3Var5.s;
        pk3Var2.f();
        ck3 ck3Var6 = this.U;
        ck3Var6.d.N(ck3Var6.a, false);
        ck3 ck3Var7 = this.U;
        ck3Var7.d.H = true;
        ck3Var7.H.H = true;
        ck3Var7.c.H = false;
        dk3Var.T4(true, true);
        dk3Var.A3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f = dk3Var.O;
        if (z) {
            f = -f;
        }
        ck3 ck3Var8 = this.U;
        ck3Var8.a.E1(ck3Var8.G, f, false);
        this.U.a.setClipChildren(false);
        this.U.a.F0();
        dk3Var.Y2();
        dk3Var.p5();
    }

    @Override // zo9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        dk3 dk3Var = this.a0;
        aVar = ((e) dk3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) dk3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // zo9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        zj3 zj3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.T != z) {
            this.T = z;
        }
        dk3 dk3Var = this.a0;
        View view = dk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) dk3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) dk3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) dk3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) dk3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) dk3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) dk3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (dk3Var.Y2 != 0 || dk3Var.a3 != 0) {
            Paint paint = dk3Var.h1;
            int i = pqb.d6;
            paint.setColor(en2.f(f, dk3Var.getThemedColor(i), dk3Var.getThemedColor(i)));
        }
        ck3 ck3Var = this.U;
        if (ck3Var != null) {
            ck3Var.a.setOpenRightFragmentProgress(f);
        }
        dk3Var.X2();
        dk3Var.c3();
        dk3Var.P2();
        dk3Var.Z2();
        ck3 ck3Var2 = dk3Var.f0[0];
        if (ck3Var2 != null && (zj3Var = ck3Var2.a) != null) {
            zj3Var.requestLayout();
        }
        View view2 = dk3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
