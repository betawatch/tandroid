// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class by0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ny0 d;

    public by0(ny0 ny0Var, boolean z, float f, float f2) {
        this.d = ny0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ny0 ny0Var = this.d;
        fy0 fy0Var = ny0Var.H;
        ky0 ky0Var = ny0Var.b0;
        ey0 ey0Var = ny0Var.x;
        ny0Var.m0 = false;
        boolean z = this.a;
        if (z) {
            ey0Var.setForceOffsetY(-nm.M(24.0f));
            ey0Var.setTopActionBarOffsetY(-nm.M(24.0f));
            ey0Var.setSwipeOffsetY(0.0f);
            f = ny0Var.l0;
        } else {
            ny0Var.I();
            ny0Var.L();
            float M = nm.M(24.0f);
            float f2 = this.b;
            ey0Var.setForceOffsetY(f2 - M);
            ey0Var.setTopActionBarOffsetY(f2 - nm.M(24.0f));
            ey0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - ny0Var.l0;
        }
        ny0Var.k0 = f;
        ky0Var.setAlpha(1.0f - f);
        ky0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ny0Var.k0);
        ny0Var.r0.setAlpha(ny0Var.k0);
        if (z) {
            ky0Var.setVisibility(8);
        }
        ey0Var.setSwipeOffsetAnimationDisallowed(false);
        ey0Var.setTranslationX(nm.V1(this.c, 0.0f, ny0Var.l0));
        ny0Var.q0.setTranslationX(0.0f);
        ny0Var.f.invalidate();
        fy0Var.setViewPortHeightOffset(0.0f);
        fy0Var.l(true, true);
        ny0Var.H();
    }
}
