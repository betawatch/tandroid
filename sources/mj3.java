// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mj3 extends bx9 {
    public final j45 d1;
    public final j45 e1;
    public final /* synthetic */ dk3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj3(dk3 dk3Var, Activity activity, dk3 dk3Var2, int i, int i2, int i3, long j, lj3 lj3Var) {
        super(activity, dk3Var2, i, i2, i3, j, lj3Var);
        this.f1 = dk3Var;
        this.d1 = new j45(2);
        this.e1 = new j45(8);
    }

    public final void T() {
        n15 n15Var;
        n15Var = ((e) this.f1).glassEngine;
        n15Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        dk3 dk3Var = this.f1;
        if (dk3Var.e0 != null || dk3Var.d3 != 0) {
            int M = pm.M(54.0f);
            aVar = ((e) dk3Var).actionBar;
            int M2 = ((pm.M(dk3Var.a) + aVar.getMeasuredHeight()) - pm.M(2.0f)) - (dk3Var.d3 != 0 ? M : 0);
            gk3 gk3Var = dk3Var.O1;
            int c = M2 + (gk3Var != null ? (int) gk3Var.c(pm.M(7.0f)) : 0);
            int q1 = eve.q1(0.7f, dk3Var.getThemedColor(eve.X5));
            j45 j45Var = this.d1;
            j45Var.b(q1);
            j45Var.c(c, 0);
            j45Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            j45Var.draw(canvas);
        }
        if (dk3Var.p4 > pm.M(32.0f)) {
            int q12 = eve.q1(0.9f, dk3Var.getThemedColor(eve.X5));
            j45 j45Var2 = this.e1;
            j45Var2.b(q12);
            j45Var2.setBounds(0, getMeasuredHeight() - dk3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            j45Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        n15 n15Var;
        super.setAlpha(f);
        n15Var = ((e) this.f1).glassEngine;
        n15Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        vv9 vv9Var = this.f1.d0;
        if (vv9Var != null) {
            vv9Var.setTranslationY(f);
        }
    }

    @Override // srf
    public final void y(int i) {
        qo0 qo0Var = this.c0;
        this.f1.K5(qo0Var != null && qo0Var.h(i) == 2);
    }
}
