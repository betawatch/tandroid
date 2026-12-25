// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ rz0 d;

    public fz0(rz0 rz0Var, boolean z, float f, float f2) {
        this.d = rz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        rz0 rz0Var = this.d;
        jz0 jz0Var = rz0Var.H;
        oz0 oz0Var = rz0Var.b0;
        iz0 iz0Var = rz0Var.x;
        rz0Var.m0 = false;
        boolean z = this.a;
        if (z) {
            iz0Var.setForceOffsetY(-cn.M(24.0f));
            iz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            iz0Var.setSwipeOffsetY(0.0f);
            f = rz0Var.l0;
        } else {
            rz0Var.I();
            rz0Var.L();
            float M = cn.M(24.0f);
            float f2 = this.b;
            iz0Var.setForceOffsetY(f2 - M);
            iz0Var.setTopActionBarOffsetY(f2 - cn.M(24.0f));
            iz0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - rz0Var.l0;
        }
        rz0Var.k0 = f;
        oz0Var.setAlpha(1.0f - f);
        oz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * rz0Var.k0);
        rz0Var.r0.setAlpha(rz0Var.k0);
        if (z) {
            oz0Var.setVisibility(8);
        }
        iz0Var.setSwipeOffsetAnimationDisallowed(false);
        iz0Var.setTranslationX(cn.V1(this.c, 0.0f, rz0Var.l0));
        rz0Var.q0.setTranslationX(0.0f);
        rz0Var.f.invalidate();
        jz0Var.setViewPortHeightOffset(0.0f);
        jz0Var.l(true, true);
        rz0Var.H();
    }
}
