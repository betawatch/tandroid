// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class io3 extends dea {
    public final zb5 d1;
    public final zb5 e1;
    public final /* synthetic */ bp3 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(bp3 bp3Var, Activity activity, bp3 bp3Var2, int i, int i2, int i3, long j, uu6 uu6Var) {
        super(activity, bp3Var2, i, i2, i3, j, uu6Var);
        this.f1 = bp3Var;
        this.d1 = new zb5(2);
        this.e1 = new zb5(8);
    }

    public final void T() {
        b95 b95Var;
        b95Var = ((e) this.f1).glassEngine;
        b95Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        bp3 bp3Var = this.f1;
        if (bp3Var.e0 != null || bp3Var.d3 != 0) {
            int M = cm.M(54.0f);
            aVar = ((e) bp3Var).actionBar;
            int M2 = ((cm.M(bp3Var.a) + aVar.getMeasuredHeight()) - cm.M(2.0f)) - (bp3Var.d3 != 0 ? M : 0);
            ep3 ep3Var = bp3Var.O1;
            int c = M2 + (ep3Var != null ? (int) ep3Var.c(cm.M(7.0f)) : 0);
            int p1 = j6c.p1(0.7f, bp3Var.getThemedColor(j6c.X5));
            zb5 zb5Var = this.d1;
            zb5Var.b(p1);
            zb5Var.c(c, 0);
            zb5Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            zb5Var.draw(canvas);
        }
        if (bp3Var.p4 > cm.M(32.0f)) {
            int p12 = j6c.p1(0.9f, bp3Var.getThemedColor(j6c.X5));
            zb5 zb5Var2 = this.e1;
            zb5Var2.b(p12);
            zb5Var2.setBounds(0, getMeasuredHeight() - bp3Var.p4, getMeasuredWidth(), getMeasuredHeight());
            zb5Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        b95 b95Var;
        super.setAlpha(f);
        b95Var = ((e) this.f1).glassEngine;
        b95Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        vca vcaVar = this.f1.d0;
        if (vcaVar != null) {
            vcaVar.setTranslationY(f);
        }
    }

    @Override // p3d
    public final void y(int i) {
        ap0 ap0Var = this.c0;
        this.f1.J5(ap0Var != null && ap0Var.h(i) == 2);
    }
}
