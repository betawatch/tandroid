// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class im3 extends l7a {
    public final a95 d1;
    public final a95 e1;
    public final /* synthetic */ an3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im3(an3 an3Var, Activity activity, an3 an3Var2, int i, int i2, int i3, long j, hm3 hm3Var) {
        super(activity, an3Var2, i, i2, i3, j, hm3Var);
        this.f1 = an3Var;
        this.d1 = new a95(2);
        this.e1 = new a95(8);
    }

    public final void T() {
        d65 d65Var;
        d65Var = ((e) this.f1).glassEngine;
        d65Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        an3 an3Var = this.f1;
        if (an3Var.e0 != null || an3Var.d3 != 0) {
            int M = nm.M(54.0f);
            aVar = ((e) an3Var).actionBar;
            int M2 = ((nm.M(an3Var.a) + aVar.getMeasuredHeight()) - nm.M(2.0f)) - (an3Var.d3 != 0 ? M : 0);
            dn3 dn3Var = an3Var.O1;
            int c = M2 + (dn3Var != null ? (int) dn3Var.c(nm.M(7.0f)) : 0);
            int q1 = yle.q1(0.7f, an3Var.getThemedColor(yle.X5));
            a95 a95Var = this.d1;
            a95Var.b(q1);
            a95Var.c(c, 0);
            a95Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            a95Var.draw(canvas);
        }
        if (an3Var.p4 > nm.M(32.0f)) {
            int q12 = yle.q1(0.9f, an3Var.getThemedColor(yle.X5));
            a95 a95Var2 = this.e1;
            a95Var2.b(q12);
            a95Var2.setBounds(0, getMeasuredHeight() - an3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            a95Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        d65 d65Var;
        super.setAlpha(f);
        d65Var = ((e) this.f1).glassEngine;
        d65Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        d6a d6aVar = this.f1.d0;
        if (d6aVar != null) {
            d6aVar.setTranslationY(f);
        }
    }

    @Override // qjf
    public final void y(int i) {
        ap0 ap0Var = this.c0;
        this.f1.I5(ap0Var != null && ap0Var.h(i) == 2);
    }
}
