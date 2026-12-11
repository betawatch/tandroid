// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class tx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ fy0 d;

    public tx0(fy0 fy0Var, boolean z, float f, float f2) {
        this.d = fy0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        fy0 fy0Var = this.d;
        xx0 xx0Var = fy0Var.E;
        cy0 cy0Var = fy0Var.Y;
        wx0 wx0Var = fy0Var.x;
        fy0Var.j0 = false;
        boolean z = this.a;
        if (z) {
            wx0Var.setForceOffsetY(-am.M(24.0f));
            wx0Var.setTopActionBarOffsetY(-am.M(24.0f));
            wx0Var.setSwipeOffsetY(0.0f);
            f = fy0Var.i0;
        } else {
            fy0Var.I();
            fy0Var.L();
            float M = am.M(24.0f);
            float f2 = this.b;
            wx0Var.setForceOffsetY(f2 - M);
            wx0Var.setTopActionBarOffsetY(f2 - am.M(24.0f));
            wx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - fy0Var.i0;
        }
        fy0Var.h0 = f;
        cy0Var.setAlpha(1.0f - f);
        cy0Var.setTranslationY((-a.getCurrentActionBarHeight()) * fy0Var.h0);
        fy0Var.o0.setAlpha(fy0Var.h0);
        if (z) {
            cy0Var.setVisibility(8);
        }
        wx0Var.setSwipeOffsetAnimationDisallowed(false);
        wx0Var.setTranslationX(am.U1(this.c, 0.0f, fy0Var.i0));
        fy0Var.n0.setTranslationX(0.0f);
        fy0Var.f.invalidate();
        xx0Var.setViewPortHeightOffset(0.0f);
        xx0Var.l(true, true);
        fy0Var.H();
    }
}
