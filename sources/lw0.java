// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class lw0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ xw0 d;

    public lw0(xw0 xw0Var, boolean z, float f, float f2) {
        this.d = xw0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        xw0 xw0Var = this.d;
        pw0 pw0Var = xw0Var.E;
        uw0 uw0Var = xw0Var.Y;
        ow0 ow0Var = xw0Var.x;
        xw0Var.j0 = false;
        boolean z = this.a;
        if (z) {
            ow0Var.setForceOffsetY(-gl.M(24.0f));
            ow0Var.setTopActionBarOffsetY(-gl.M(24.0f));
            ow0Var.setSwipeOffsetY(0.0f);
            f = xw0Var.i0;
        } else {
            xw0Var.I();
            xw0Var.L();
            float M = gl.M(24.0f);
            float f2 = this.b;
            ow0Var.setForceOffsetY(f2 - M);
            ow0Var.setTopActionBarOffsetY(f2 - gl.M(24.0f));
            ow0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - xw0Var.i0;
        }
        xw0Var.h0 = f;
        uw0Var.setAlpha(1.0f - f);
        uw0Var.setTranslationY((-a.getCurrentActionBarHeight()) * xw0Var.h0);
        xw0Var.o0.setAlpha(xw0Var.h0);
        if (z) {
            uw0Var.setVisibility(8);
        }
        ow0Var.setSwipeOffsetAnimationDisallowed(false);
        ow0Var.setTranslationX(gl.S1(this.c, 0.0f, xw0Var.i0));
        xw0Var.n0.setTranslationX(0.0f);
        xw0Var.f.invalidate();
        pw0Var.setViewPortHeightOffset(0.0f);
        pw0Var.l(true, true);
        xw0Var.H();
    }
}
