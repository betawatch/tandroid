// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class ix0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ux0 d;

    public ix0(ux0 ux0Var, boolean z, float f, float f2) {
        this.d = ux0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ux0 ux0Var = this.d;
        mx0 mx0Var = ux0Var.E;
        rx0 rx0Var = ux0Var.Y;
        lx0 lx0Var = ux0Var.x;
        ux0Var.j0 = false;
        boolean z = this.a;
        if (z) {
            lx0Var.setForceOffsetY(-ol.M(24.0f));
            lx0Var.setTopActionBarOffsetY(-ol.M(24.0f));
            lx0Var.setSwipeOffsetY(0.0f);
            f = ux0Var.i0;
        } else {
            ux0Var.I();
            ux0Var.L();
            float M = ol.M(24.0f);
            float f2 = this.b;
            lx0Var.setForceOffsetY(f2 - M);
            lx0Var.setTopActionBarOffsetY(f2 - ol.M(24.0f));
            lx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - ux0Var.i0;
        }
        ux0Var.h0 = f;
        rx0Var.setAlpha(1.0f - f);
        rx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ux0Var.h0);
        ux0Var.o0.setAlpha(ux0Var.h0);
        if (z) {
            rx0Var.setVisibility(8);
        }
        lx0Var.setSwipeOffsetAnimationDisallowed(false);
        lx0Var.setTranslationX(ol.S1(this.c, 0.0f, ux0Var.i0));
        ux0Var.n0.setTranslationX(0.0f);
        ux0Var.f.invalidate();
        mx0Var.setViewPortHeightOffset(0.0f);
        mx0Var.l(true, true);
        ux0Var.H();
    }
}
