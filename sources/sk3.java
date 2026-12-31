// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sk3 extends l1a {
    public final f65 d1;
    public final f65 e1;
    public final /* synthetic */ jl3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(jl3 jl3Var, Activity activity, jl3 jl3Var2, int i, int i2, int i3, long j, rk3 rk3Var) {
        super(activity, jl3Var2, i, i2, i3, j, rk3Var);
        this.f1 = jl3Var;
        this.d1 = new f65(2);
        this.e1 = new f65(8);
    }

    public final void T() {
        j35 j35Var;
        j35Var = ((e) this.f1).glassEngine;
        j35Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        jl3 jl3Var = this.f1;
        if (jl3Var.e0 != null || jl3Var.d3 != 0) {
            int M = pm.M(54.0f);
            aVar = ((e) jl3Var).actionBar;
            int M2 = ((pm.M(jl3Var.a) + aVar.getMeasuredHeight()) - pm.M(2.0f)) - (jl3Var.d3 != 0 ? M : 0);
            ml3 ml3Var = jl3Var.O1;
            int c = M2 + (ml3Var != null ? (int) ml3Var.c(pm.M(7.0f)) : 0);
            int q1 = ave.q1(0.7f, jl3Var.getThemedColor(ave.X5));
            f65 f65Var = this.d1;
            f65Var.b(q1);
            f65Var.c(c, 0);
            f65Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            f65Var.draw(canvas);
        }
        if (jl3Var.p4 > pm.M(32.0f)) {
            int q12 = ave.q1(0.9f, jl3Var.getThemedColor(ave.X5));
            f65 f65Var2 = this.e1;
            f65Var2.b(q12);
            f65Var2.setBounds(0, getMeasuredHeight() - jl3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            f65Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        j35 j35Var;
        super.setAlpha(f);
        j35Var = ((e) this.f1).glassEngine;
        j35Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        f0a f0aVar = this.f1.d0;
        if (f0aVar != null) {
            f0aVar.setTranslationY(f);
        }
    }

    @Override // urf
    public final void w(int i) {
        to0 to0Var = this.c0;
        this.f1.K5(to0Var != null && to0Var.h(i) == 2);
    }
}
