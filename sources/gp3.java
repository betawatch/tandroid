// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gp3 extends kfa {
    public final cd5 d1;
    public final cd5 e1;
    public final /* synthetic */ zp3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp3(zp3 zp3Var, Activity activity, zp3 zp3Var2, int i, int i2, int i3, long j, hk3 hk3Var) {
        super(activity, zp3Var2, i, i2, i3, j, hk3Var);
        this.f1 = zp3Var;
        this.d1 = new cd5(2);
        this.e1 = new cd5(8);
    }

    public final void T() {
        ea5 ea5Var;
        ea5Var = ((e) this.f1).glassEngine;
        ea5Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        zp3 zp3Var = this.f1;
        if (zp3Var.e0 != null || zp3Var.d3 != 0) {
            int M = an.M(54.0f);
            aVar = ((e) zp3Var).actionBar;
            int M2 = ((an.M(zp3Var.a) + aVar.getMeasuredHeight()) - an.M(2.0f)) - (zp3Var.d3 != 0 ? M : 0);
            cq3 cq3Var = zp3Var.O1;
            int c = M2 + (cq3Var != null ? (int) cq3Var.c(an.M(7.0f)) : 0);
            int q1 = ord.q1(0.7f, zp3Var.getThemedColor(ord.X5));
            cd5 cd5Var = this.d1;
            cd5Var.b(q1);
            cd5Var.c(c, 0);
            cd5Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            cd5Var.draw(canvas);
        }
        if (zp3Var.p4 > an.M(32.0f)) {
            int q12 = ord.q1(0.9f, zp3Var.getThemedColor(ord.X5));
            cd5 cd5Var2 = this.e1;
            cd5Var2.b(q12);
            cd5Var2.setBounds(0, getMeasuredHeight() - zp3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            cd5Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        ea5 ea5Var;
        super.setAlpha(f);
        ea5Var = ((e) this.f1).glassEngine;
        ea5Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cea ceaVar = this.f1.d0;
        if (ceaVar != null) {
            ceaVar.setTranslationY(f);
        }
    }

    @Override // fpe
    public final void x(int i) {
        wp0 wp0Var = this.c0;
        this.f1.I5(wp0Var != null && wp0Var.h(i) == 2);
    }
}
