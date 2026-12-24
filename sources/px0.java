// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class px0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ by0 d;

    public px0(by0 by0Var, boolean z, float f, float f2) {
        this.d = by0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        by0 by0Var = this.d;
        tx0 tx0Var = by0Var.E;
        yx0 yx0Var = by0Var.Y;
        sx0 sx0Var = by0Var.x;
        by0Var.j0 = false;
        boolean z = this.a;
        if (z) {
            sx0Var.setForceOffsetY(-bm.M(24.0f));
            sx0Var.setTopActionBarOffsetY(-bm.M(24.0f));
            sx0Var.setSwipeOffsetY(0.0f);
            f = by0Var.i0;
        } else {
            by0Var.I();
            by0Var.L();
            float M = bm.M(24.0f);
            float f2 = this.b;
            sx0Var.setForceOffsetY(f2 - M);
            sx0Var.setTopActionBarOffsetY(f2 - bm.M(24.0f));
            sx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - by0Var.i0;
        }
        by0Var.h0 = f;
        yx0Var.setAlpha(1.0f - f);
        yx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * by0Var.h0);
        by0Var.o0.setAlpha(by0Var.h0);
        if (z) {
            yx0Var.setVisibility(8);
        }
        sx0Var.setSwipeOffsetAnimationDisallowed(false);
        sx0Var.setTranslationX(bm.V1(this.c, 0.0f, by0Var.i0));
        by0Var.n0.setTranslationX(0.0f);
        by0Var.f.invalidate();
        tx0Var.setViewPortHeightOffset(0.0f);
        tx0Var.l(true, true);
        by0Var.H();
    }
}
