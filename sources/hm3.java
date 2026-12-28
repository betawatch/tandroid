// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hm3 extends p5a {
    public final z85 d1;
    public final z85 e1;
    public final /* synthetic */ zm3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm3(zm3 zm3Var, Activity activity, zm3 zm3Var2, int i, int i2, int i3, long j, gm3 gm3Var) {
        super(activity, zm3Var2, i, i2, i3, j, gm3Var);
        this.f1 = zm3Var;
        this.d1 = new z85(2);
        this.e1 = new z85(8);
    }

    public final void T() {
        c65 c65Var;
        c65Var = ((e) this.f1).glassEngine;
        c65Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        zm3 zm3Var = this.f1;
        if (zm3Var.e0 != null || zm3Var.d3 != 0) {
            int M = nm.M(54.0f);
            aVar = ((e) zm3Var).actionBar;
            int M2 = ((nm.M(zm3Var.a) + aVar.getMeasuredHeight()) - nm.M(2.0f)) - (zm3Var.d3 != 0 ? M : 0);
            cn3 cn3Var = zm3Var.O1;
            int c = M2 + (cn3Var != null ? (int) cn3Var.c(nm.M(7.0f)) : 0);
            int q1 = aje.q1(0.7f, zm3Var.getThemedColor(aje.X5));
            z85 z85Var = this.d1;
            z85Var.b(q1);
            z85Var.c(c, 0);
            z85Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            z85Var.draw(canvas);
        }
        if (zm3Var.p4 > nm.M(32.0f)) {
            int q12 = aje.q1(0.9f, zm3Var.getThemedColor(aje.X5));
            z85 z85Var2 = this.e1;
            z85Var2.b(q12);
            z85Var2.setBounds(0, getMeasuredHeight() - zm3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            z85Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        c65 c65Var;
        super.setAlpha(f);
        c65Var = ((e) this.f1).glassEngine;
        c65Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        i4a i4aVar = this.f1.d0;
        if (i4aVar != null) {
            i4aVar.setTranslationY(f);
        }
    }

    @Override // tff
    public final void y(int i) {
        ap0 ap0Var = this.c0;
        this.f1.I5(ap0Var != null && ap0Var.h(i) == 2);
    }
}
