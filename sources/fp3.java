// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fp3 extends lea {
    public final bd5 d1;
    public final bd5 e1;
    public final /* synthetic */ yp3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp3(yp3 yp3Var, Activity activity, yp3 yp3Var2, int i, int i2, int i3, long j, gk3 gk3Var) {
        super(activity, yp3Var2, i, i2, i3, j, gk3Var);
        this.f1 = yp3Var;
        this.d1 = new bd5(2);
        this.e1 = new bd5(8);
    }

    public final void T() {
        da5 da5Var;
        da5Var = ((e) this.f1).glassEngine;
        da5Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        yp3 yp3Var = this.f1;
        if (yp3Var.e0 != null || yp3Var.d3 != 0) {
            int M = an.M(54.0f);
            aVar = ((e) yp3Var).actionBar;
            int M2 = ((an.M(yp3Var.a) + aVar.getMeasuredHeight()) - an.M(2.0f)) - (yp3Var.d3 != 0 ? M : 0);
            bq3 bq3Var = yp3Var.O1;
            int c = M2 + (bq3Var != null ? (int) bq3Var.c(an.M(7.0f)) : 0);
            int q1 = fqd.q1(0.7f, yp3Var.getThemedColor(fqd.X5));
            bd5 bd5Var = this.d1;
            bd5Var.b(q1);
            bd5Var.c(c, 0);
            bd5Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            bd5Var.draw(canvas);
        }
        if (yp3Var.p4 > an.M(32.0f)) {
            int q12 = fqd.q1(0.9f, yp3Var.getThemedColor(fqd.X5));
            bd5 bd5Var2 = this.e1;
            bd5Var2.b(q12);
            bd5Var2.setBounds(0, getMeasuredHeight() - yp3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            bd5Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        da5 da5Var;
        super.setAlpha(f);
        da5Var = ((e) this.f1).glassEngine;
        da5Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dda ddaVar = this.f1.d0;
        if (ddaVar != null) {
            ddaVar.setTranslationY(f);
        }
    }

    @Override // qne
    public final void x(int i) {
        wp0 wp0Var = this.c0;
        this.f1.I5(wp0Var != null && wp0Var.h(i) == 2);
    }
}
