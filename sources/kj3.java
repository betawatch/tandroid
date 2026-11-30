// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kj3 extends zz9 {
    public final k25 b1;
    public final k25 c1;
    public final /* synthetic */ dk3 d1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj3(dk3 dk3Var, Activity activity, dk3 dk3Var2, int i, int i2, int i3, long j, jj3 jj3Var) {
        super(activity, dk3Var2, i, i2, i3, j, jj3Var);
        this.d1 = dk3Var;
        this.b1 = new k25(2);
        this.c1 = new k25(8);
    }

    public final void U() {
        sz4 sz4Var;
        sz4Var = ((e) this.d1).glassEngine;
        sz4Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        dk3 dk3Var = this.d1;
        if (dk3Var.b0 != null || dk3Var.a3 != 0) {
            int M = gl.M(54.0f);
            aVar = ((e) dk3Var).actionBar;
            int M2 = ((gl.M(dk3Var.a) + aVar.getMeasuredHeight()) - gl.M(2.0f)) - (dk3Var.a3 != 0 ? M : 0);
            gk3 gk3Var = dk3Var.L1;
            int c = M2 + (gk3Var != null ? (int) gk3Var.c(gl.M(7.0f)) : 0);
            int p1 = pqb.p1(0.7f, dk3Var.getThemedColor(pqb.d6));
            k25 k25Var = this.b1;
            k25Var.b(p1);
            k25Var.c(c, 0);
            k25Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            k25Var.draw(canvas);
        }
        if (dk3Var.m4 > gl.M(32.0f)) {
            int p12 = pqb.p1(0.9f, dk3Var.getThemedColor(pqb.d6));
            k25 k25Var2 = this.c1;
            k25Var2.b(p12);
            k25Var2.setBounds(0, getMeasuredHeight() - dk3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            k25Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        sz4 sz4Var;
        super.setAlpha(f);
        sz4Var = ((e) this.d1).glassEngine;
        sz4Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        oy9 oy9Var = this.d1.a0;
        if (oy9Var != null) {
            oy9Var.setTranslationY(f);
        }
    }

    @Override // mlc
    public final void z(int i) {
        bn0 bn0Var = this.W;
        this.d1.z5(bn0Var != null && bn0Var.h(i) == 2);
    }
}
