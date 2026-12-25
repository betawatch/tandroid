// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lp3 extends sea {
    public final fd5 d1;
    public final fd5 e1;
    public final /* synthetic */ eq3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp3(eq3 eq3Var, Activity activity, eq3 eq3Var2, int i, int i2, int i3, long j, bw6 bw6Var) {
        super(activity, eq3Var2, i, i2, i3, j, bw6Var);
        this.f1 = eq3Var;
        this.d1 = new fd5(2);
        this.e1 = new fd5(8);
    }

    public final void T() {
        ia5 ia5Var;
        ia5Var = ((e) this.f1).glassEngine;
        ia5Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        eq3 eq3Var = this.f1;
        if (eq3Var.e0 != null || eq3Var.d3 != 0) {
            int M = cn.M(54.0f);
            aVar = ((e) eq3Var).actionBar;
            int M2 = ((cn.M(eq3Var.a) + aVar.getMeasuredHeight()) - cn.M(2.0f)) - (eq3Var.d3 != 0 ? M : 0);
            hq3 hq3Var = eq3Var.O1;
            int c = M2 + (hq3Var != null ? (int) hq3Var.c(cn.M(7.0f)) : 0);
            int q1 = d7c.q1(0.7f, eq3Var.getThemedColor(d7c.X5));
            fd5 fd5Var = this.d1;
            fd5Var.b(q1);
            fd5Var.c(c, 0);
            fd5Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            fd5Var.draw(canvas);
        }
        if (eq3Var.p4 > cn.M(32.0f)) {
            int q12 = d7c.q1(0.9f, eq3Var.getThemedColor(d7c.X5));
            fd5 fd5Var2 = this.e1;
            fd5Var2.b(q12);
            fd5Var2.setBounds(0, getMeasuredHeight() - eq3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            fd5Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        ia5 ia5Var;
        super.setAlpha(f);
        ia5Var = ((e) this.f1).glassEngine;
        ia5Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kda kdaVar = this.f1.d0;
        if (kdaVar != null) {
            kdaVar.setTranslationY(f);
        }
    }

    @Override // o4d
    public final void y(int i) {
        zp0 zp0Var = this.c0;
        this.f1.I5(zp0Var != null && zp0Var.h(i) == 2);
    }
}
