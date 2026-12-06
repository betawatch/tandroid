// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class el3 extends q4a {
    public final m55 a1;
    public final m55 b1;
    public final /* synthetic */ xl3 c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el3(xl3 xl3Var, Activity activity, xl3 xl3Var2, int i, int i2, int i3, long j, bu9 bu9Var) {
        super(activity, xl3Var2, i, i2, i3, j, bu9Var);
        this.c1 = xl3Var;
        this.a1 = new m55(2);
        this.b1 = new m55(8);
    }

    public final void T() {
        t25 t25Var;
        t25Var = ((e) this.c1).glassEngine;
        t25Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        xl3 xl3Var = this.c1;
        if (xl3Var.b0 != null || xl3Var.a3 != 0) {
            int M = ul.M(54.0f);
            aVar = ((e) xl3Var).actionBar;
            int M2 = ((ul.M(xl3Var.a) + aVar.getMeasuredHeight()) - ul.M(2.0f)) - (xl3Var.a3 != 0 ? M : 0);
            am3 am3Var = xl3Var.L1;
            int c = M2 + (am3Var != null ? (int) am3Var.c(ul.M(7.0f)) : 0);
            int r1 = svb.r1(0.7f, xl3Var.getThemedColor(svb.d6));
            m55 m55Var = this.a1;
            m55Var.b(r1);
            m55Var.c(c, 0);
            m55Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            m55Var.draw(canvas);
        }
        if (xl3Var.m4 > ul.M(32.0f)) {
            int r12 = svb.r1(0.9f, xl3Var.getThemedColor(svb.d6));
            m55 m55Var2 = this.b1;
            m55Var2.b(r12);
            m55Var2.setBounds(0, getMeasuredHeight() - xl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            m55Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        t25 t25Var;
        super.setAlpha(f);
        t25Var = ((e) this.c1).glassEngine;
        t25Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        g3a g3aVar = this.c1.a0;
        if (g3aVar != null) {
            g3aVar.setTranslationY(f);
        }
    }

    @Override // tqc
    public final void y(int i) {
        eo0 eo0Var = this.W;
        this.c1.A5(eo0Var != null && eo0Var.h(i) == 2);
    }
}
