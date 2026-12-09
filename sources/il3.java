// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class il3 extends k5a {
    public final q65 a1;
    public final q65 b1;
    public final /* synthetic */ bm3 c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(bm3 bm3Var, Activity activity, bm3 bm3Var2, int i, int i2, int i3, long j, xu9 xu9Var) {
        super(activity, bm3Var2, i, i2, i3, j, xu9Var);
        this.c1 = bm3Var;
        this.a1 = new q65(2);
        this.b1 = new q65(8);
    }

    public final void T() {
        y35 y35Var;
        y35Var = ((e) this.c1).glassEngine;
        y35Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        bm3 bm3Var = this.c1;
        if (bm3Var.b0 != null || bm3Var.a3 != 0) {
            int M = bm.M(54.0f);
            aVar = ((e) bm3Var).actionBar;
            int M2 = ((bm.M(bm3Var.a) + aVar.getMeasuredHeight()) - bm.M(2.0f)) - (bm3Var.a3 != 0 ? M : 0);
            em3 em3Var = bm3Var.L1;
            int c = M2 + (em3Var != null ? (int) em3Var.c(bm.M(7.0f)) : 0);
            int r1 = nwb.r1(0.7f, bm3Var.getThemedColor(nwb.d6));
            q65 q65Var = this.a1;
            q65Var.b(r1);
            q65Var.c(c, 0);
            q65Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            q65Var.draw(canvas);
        }
        if (bm3Var.m4 > bm.M(32.0f)) {
            int r12 = nwb.r1(0.9f, bm3Var.getThemedColor(nwb.d6));
            q65 q65Var2 = this.b1;
            q65Var2.b(r12);
            q65Var2.setBounds(0, getMeasuredHeight() - bm3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            q65Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        y35 y35Var;
        super.setAlpha(f);
        y35Var = ((e) this.c1).glassEngine;
        y35Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        c4a c4aVar = this.c1.a0;
        if (c4aVar != null) {
            c4aVar.setTranslationY(f);
        }
    }

    @Override // mrc
    public final void y(int i) {
        jo0 jo0Var = this.W;
        this.c1.A5(jo0Var != null && jo0Var.h(i) == 2);
    }
}
