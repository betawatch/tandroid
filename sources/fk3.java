// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fk3 extends j2a {
    public final c45 b1;
    public final c45 c1;
    public final /* synthetic */ yk3 d1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(yk3 yk3Var, Activity activity, yk3 yk3Var2, int i, int i2, int i3, long j, l25 l25Var) {
        super(activity, yk3Var2, i, i2, i3, j, l25Var);
        this.d1 = yk3Var;
        this.b1 = new c45(2);
        this.c1 = new c45(8);
    }

    public final void T() {
        j15 j15Var;
        j15Var = ((e) this.d1).glassEngine;
        j15Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        yk3 yk3Var = this.d1;
        if (yk3Var.b0 != null || yk3Var.a3 != 0) {
            int M = gl.M(54.0f);
            aVar = ((e) yk3Var).actionBar;
            int M2 = ((gl.M(yk3Var.a) + aVar.getMeasuredHeight()) - gl.M(2.0f)) - (yk3Var.a3 != 0 ? M : 0);
            bl3 bl3Var = yk3Var.L1;
            int c = M2 + (bl3Var != null ? (int) bl3Var.c(gl.M(7.0f)) : 0);
            int p1 = etb.p1(0.7f, yk3Var.getThemedColor(etb.d6));
            c45 c45Var = this.b1;
            c45Var.b(p1);
            c45Var.c(c, 0);
            c45Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            c45Var.draw(canvas);
        }
        if (yk3Var.m4 > gl.M(32.0f)) {
            int p12 = etb.p1(0.9f, yk3Var.getThemedColor(etb.d6));
            c45 c45Var2 = this.c1;
            c45Var2.b(p12);
            c45Var2.setBounds(0, getMeasuredHeight() - yk3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            c45Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        j15 j15Var;
        super.setAlpha(f);
        j15Var = ((e) this.d1).glassEngine;
        j15Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        z0a z0aVar = this.d1.a0;
        if (z0aVar != null) {
            z0aVar.setTranslationY(f);
        }
    }

    @Override // boc
    public final void y(int i) {
        mn0 mn0Var = this.W;
        this.d1.A5(mn0Var != null && mn0Var.h(i) == 2);
    }
}
