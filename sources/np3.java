// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class np3 extends sfa {
    public final id5 d1;
    public final id5 e1;
    public final /* synthetic */ gq3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np3(gq3 gq3Var, Activity activity, gq3 gq3Var2, int i, int i2, int i3, long j, ew6 ew6Var) {
        super(activity, gq3Var2, i, i2, i3, j, ew6Var);
        this.f1 = gq3Var;
        this.d1 = new id5(2);
        this.e1 = new id5(8);
    }

    public final void T() {
        ka5 ka5Var;
        ka5Var = ((e) this.f1).glassEngine;
        ka5Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        gq3 gq3Var = this.f1;
        if (gq3Var.e0 != null || gq3Var.d3 != 0) {
            int M = cn.M(54.0f);
            aVar = ((e) gq3Var).actionBar;
            int M2 = ((cn.M(gq3Var.a) + aVar.getMeasuredHeight()) - cn.M(2.0f)) - (gq3Var.d3 != 0 ? M : 0);
            jq3 jq3Var = gq3Var.O1;
            int c = M2 + (jq3Var != null ? (int) jq3Var.c(cn.M(7.0f)) : 0);
            int q1 = l8c.q1(0.7f, gq3Var.getThemedColor(l8c.X5));
            id5 id5Var = this.d1;
            id5Var.b(q1);
            id5Var.c(c, 0);
            id5Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            id5Var.draw(canvas);
        }
        if (gq3Var.p4 > cn.M(32.0f)) {
            int q12 = l8c.q1(0.9f, gq3Var.getThemedColor(l8c.X5));
            id5 id5Var2 = this.e1;
            id5Var2.b(q12);
            id5Var2.setBounds(0, getMeasuredHeight() - gq3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            id5Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        ka5 ka5Var;
        super.setAlpha(f);
        ka5Var = ((e) this.f1).glassEngine;
        ka5Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kea keaVar = this.f1.d0;
        if (keaVar != null) {
            keaVar.setTranslationY(f);
        }
    }

    @Override // z5d
    public final void y(int i) {
        aq0 aq0Var = this.c0;
        this.f1.I5(aq0Var != null && aq0Var.h(i) == 2);
    }
}
