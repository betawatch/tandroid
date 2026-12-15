// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ul3 extends g6a {
    public final g75 a1;
    public final g75 b1;
    public final /* synthetic */ nm3 c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(nm3 nm3Var, Activity activity, nm3 nm3Var2, int i, int i2, int i3, long j, ui9 ui9Var) {
        super(activity, nm3Var2, i, i2, i3, j, ui9Var);
        this.c1 = nm3Var;
        this.a1 = new g75(2);
        this.b1 = new g75(8);
    }

    public final void T() {
        j45 j45Var;
        j45Var = ((e) this.c1).glassEngine;
        j45Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        nm3 nm3Var = this.c1;
        if (nm3Var.b0 != null || nm3Var.a3 != 0) {
            int M = bm.M(54.0f);
            aVar = ((e) nm3Var).actionBar;
            int M2 = ((bm.M(nm3Var.a) + aVar.getMeasuredHeight()) - bm.M(2.0f)) - (nm3Var.a3 != 0 ? M : 0);
            qm3 qm3Var = nm3Var.L1;
            int c = M2 + (qm3Var != null ? (int) qm3Var.c(bm.M(7.0f)) : 0);
            int p1 = vxb.p1(0.7f, nm3Var.getThemedColor(vxb.X5));
            g75 g75Var = this.a1;
            g75Var.b(p1);
            g75Var.c(c, 0);
            g75Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            g75Var.draw(canvas);
        }
        if (nm3Var.m4 > bm.M(32.0f)) {
            int p12 = vxb.p1(0.9f, nm3Var.getThemedColor(vxb.X5));
            g75 g75Var2 = this.b1;
            g75Var2.b(p12);
            g75Var2.setBounds(0, getMeasuredHeight() - nm3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            g75Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        j45 j45Var;
        super.setAlpha(f);
        j45Var = ((e) this.c1).glassEngine;
        j45Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        y4a y4aVar = this.c1.a0;
        if (y4aVar != null) {
            y4aVar.setTranslationY(f);
        }
    }

    @Override // vsc
    public final void y(int i) {
        ko0 ko0Var = this.W;
        this.c1.B5(ko0Var != null && ko0Var.h(i) == 2);
    }
}
