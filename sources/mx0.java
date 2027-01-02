// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ xx0 d;

    public mx0(xx0 xx0Var, boolean z, float f, float f2) {
        this.d = xx0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        xx0 xx0Var = this.d;
        qx0 qx0Var = xx0Var.H;
        ux0 ux0Var = xx0Var.b0;
        px0 px0Var = xx0Var.x;
        xx0Var.m0 = false;
        boolean z = this.a;
        if (z) {
            px0Var.setForceOffsetY(-pm.M(24.0f));
            px0Var.setTopActionBarOffsetY(-pm.M(24.0f));
            px0Var.setSwipeOffsetY(0.0f);
            f = xx0Var.l0;
        } else {
            xx0Var.I();
            xx0Var.L();
            float M = pm.M(24.0f);
            float f2 = this.b;
            px0Var.setForceOffsetY(f2 - M);
            px0Var.setTopActionBarOffsetY(f2 - pm.M(24.0f));
            px0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - xx0Var.l0;
        }
        xx0Var.k0 = f;
        ux0Var.setAlpha(1.0f - f);
        ux0Var.setTranslationY((-a.getCurrentActionBarHeight()) * xx0Var.k0);
        xx0Var.r0.setAlpha(xx0Var.k0);
        if (z) {
            ux0Var.setVisibility(8);
        }
        px0Var.setSwipeOffsetAnimationDisallowed(false);
        px0Var.setTranslationX(pm.V1(this.c, 0.0f, xx0Var.l0));
        xx0Var.q0.setTranslationX(0.0f);
        xx0Var.f.invalidate();
        qx0Var.setViewPortHeightOffset(0.0f);
        qx0Var.l(true, true);
        xx0Var.H();
    }
}
