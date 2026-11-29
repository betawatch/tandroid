// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hk3 extends h0a {
    public final f35 b1;
    public final f35 c1;
    public final /* synthetic */ bl3 d1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk3(bl3 bl3Var, Activity activity, bl3 bl3Var2, int i, int i2, int i3, long j, jcd jcdVar) {
        super(activity, bl3Var2, i, i2, i3, j, jcdVar);
        this.d1 = bl3Var;
        this.b1 = new f35(2);
        this.c1 = new f35(8);
    }

    public final void U() {
        o05 o05Var;
        o05Var = ((e) this.d1).glassEngine;
        o05Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        bl3 bl3Var = this.d1;
        if (bl3Var.b0 != null || bl3Var.a3 != 0) {
            int L = hm.L(54.0f);
            aVar = ((e) bl3Var).actionBar;
            int L2 = ((hm.L(bl3Var.a) + aVar.getMeasuredHeight()) - hm.L(2.0f)) - (bl3Var.a3 != 0 ? L : 0);
            el3 el3Var = bl3Var.L1;
            int c = L2 + (el3Var != null ? (int) el3Var.c(hm.L(7.0f)) : 0);
            int p1 = brb.p1(0.7f, bl3Var.getThemedColor(brb.d6));
            f35 f35Var = this.b1;
            f35Var.b(p1);
            f35Var.c(c, 0);
            f35Var.setBounds(0, 0, getMeasuredWidth(), c + L);
            f35Var.draw(canvas);
        }
        if (bl3Var.m4 > hm.L(32.0f)) {
            int p12 = brb.p1(0.9f, bl3Var.getThemedColor(brb.d6));
            f35 f35Var2 = this.c1;
            f35Var2.b(p12);
            f35Var2.setBounds(0, getMeasuredHeight() - bl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            f35Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        o05 o05Var;
        super.setAlpha(f);
        o05Var = ((e) this.d1).glassEngine;
        o05Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        wy9 wy9Var = this.d1.a0;
        if (wy9Var != null) {
            wy9Var.setTranslationY(f);
        }
    }

    @Override // xlc
    public final void z(int i) {
        bo0 bo0Var = this.W;
        this.d1.A5(bo0Var != null && bo0Var.h(i) == 2);
    }
}
