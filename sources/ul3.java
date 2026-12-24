// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ul3 extends i8a {
    public final t75 a1;
    public final t75 b1;
    public final /* synthetic */ om3 c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(om3 om3Var, Activity activity, om3 om3Var2, int i, int i2, int i3, long j, mnd mndVar) {
        super(activity, om3Var2, i, i2, i3, j, mndVar);
        this.c1 = om3Var;
        this.a1 = new t75(2);
        this.b1 = new t75(8);
    }

    public final void T() {
        x45 x45Var;
        x45Var = ((e) this.c1).glassEngine;
        x45Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        om3 om3Var = this.c1;
        if (om3Var.b0 != null || om3Var.a3 != 0) {
            int M = bm.M(54.0f);
            aVar = ((e) om3Var).actionBar;
            int M2 = ((bm.M(om3Var.a) + aVar.getMeasuredHeight()) - bm.M(2.0f)) - (om3Var.a3 != 0 ? M : 0);
            rm3 rm3Var = om3Var.L1;
            int c = M2 + (rm3Var != null ? (int) rm3Var.c(bm.M(7.0f)) : 0);
            int p1 = p0c.p1(0.7f, om3Var.getThemedColor(p0c.X5));
            t75 t75Var = this.a1;
            t75Var.b(p1);
            t75Var.c(c, 0);
            t75Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            t75Var.draw(canvas);
        }
        if (om3Var.m4 > bm.M(32.0f)) {
            int p12 = p0c.p1(0.9f, om3Var.getThemedColor(p0c.X5));
            t75 t75Var2 = this.b1;
            t75Var2.b(p12);
            t75Var2.setBounds(0, getMeasuredHeight() - om3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            t75Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        x45 x45Var;
        super.setAlpha(f);
        x45Var = ((e) this.c1).glassEngine;
        x45Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a7a a7aVar = this.c1.a0;
        if (a7aVar != null) {
            a7aVar.setTranslationY(f);
        }
    }

    @Override // owc
    public final void y(int i) {
        io0 io0Var = this.W;
        this.c1.B5(io0Var != null && io0Var.h(i) == 2);
    }
}
