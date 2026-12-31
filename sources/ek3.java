// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ek3 extends jq9 {
    public boolean W;
    public il3 a0;
    public final /* synthetic */ cl3 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ jl3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek3(jl3 jl3Var, Context context, cl3 cl3Var, Context context2) {
        super(context);
        this.d0 = jl3Var;
        this.b0 = cl3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new ep((int[]) null);
        this.Q = true;
    }

    @Override // jq9
    public final void d(boolean z) {
        il3 il3Var = this.a0;
        il3Var.c.G = true;
        il3Var.d.N(this.a0.a, c());
        il3 il3Var2 = this.a0;
        il3Var2.d.K = false;
        il3Var2.K.K = false;
        jl3 jl3Var = this.d0;
        jl3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        jl3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            jl3Var.U = true;
            if (jl3Var.R != 0.0f) {
                jl3Var.V = true;
            }
            View view = jl3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        sk3 sk3Var = jl3Var.G0;
        if (sk3Var != null) {
            sk3Var.S();
        }
        jl3Var.C5(false, true);
        jl3Var.g3();
        jl3Var.A5();
    }

    @Override // jq9
    public final void e(boolean z) {
        j35 j35Var;
        int i;
        jl3 jl3Var = this.d0;
        jl3Var.H = true;
        jl3Var.I = z;
        this.b0.requestLayout();
        il3 il3Var = jl3Var.i0[0];
        this.a0 = il3Var;
        if (il3Var.J == null) {
            il3Var.J = new ck3(this.c0, null);
            j35Var = ((e) jl3Var).glassEngine;
            j35Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new dk3(this, this.a0));
            il3 il3Var2 = this.a0;
            int i2 = this.a0.s;
            int i3 = jl3Var.b3;
            boolean z2 = jl3Var.q2;
            ArrayList arrayList = jl3Var.N2;
            i = ((e) jl3Var).currentAccount;
            il3Var2.K = new ul3(jl3Var, this.c0, i2, i3, z2, arrayList, i, jl3Var.K);
            il3 il3Var3 = this.a0;
            ul3 ul3Var = il3Var3.K;
            ul3Var.W = true;
            il3Var3.J.setAdapter(ul3Var);
            il3 il3Var4 = this.a0;
            il3Var4.addView(il3Var4.J);
        }
        if (!z) {
            jl3Var.U = false;
            rc9 O = this.a0.a.O((jl3Var.F3() && this.a0.s == 0) ? 1 : 0, false);
            jl3Var.f5((O == null || O.a.getTop() < this.a0.a.getPaddingTop()) ? -jl3Var.x3() : 0.0f);
        }
        this.a0.a.I0();
        il3 il3Var5 = this.a0;
        ul3 ul3Var2 = il3Var5.K;
        ul3Var2.h = il3Var5.s;
        ul3Var2.f();
        il3 il3Var6 = this.a0;
        il3Var6.d.N(il3Var6.a, false);
        il3 il3Var7 = this.a0;
        il3Var7.d.K = true;
        il3Var7.K.K = true;
        il3Var7.c.H = false;
        jl3Var.c5(true, true);
        jl3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f = jl3Var.R;
        if (z) {
            f = -f;
        }
        il3 il3Var8 = this.a0;
        il3Var8.a.K1(il3Var8.J, f, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        jl3Var.g3();
        jl3Var.A5();
    }

    @Override // jq9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        jl3 jl3Var = this.d0;
        aVar = ((e) jl3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) jl3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // jq9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        fl3 fl3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.W != z) {
            this.W = z;
        }
        jl3 jl3Var = this.d0;
        View view = jl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) jl3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) jl3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) jl3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) jl3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) jl3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) jl3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (jl3Var.b3 != 0 || jl3Var.d3 != 0) {
            Paint paint = jl3Var.k1;
            int i = ave.X5;
            paint.setColor(en2.f(f, jl3Var.getThemedColor(i), jl3Var.getThemedColor(i)));
        }
        il3 il3Var = this.a0;
        if (il3Var != null) {
            il3Var.a.setOpenRightFragmentProgress(f);
        }
        jl3Var.f3();
        jl3Var.k3();
        jl3Var.X2();
        jl3Var.h3();
        il3 il3Var2 = jl3Var.i0[0];
        if (il3Var2 != null && (fl3Var = il3Var2.a) != null) {
            fl3Var.requestLayout();
        }
        View view2 = jl3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
