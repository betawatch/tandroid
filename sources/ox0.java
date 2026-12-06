// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ox0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ay0 d;

    public ox0(ay0 ay0Var, boolean z, float f, float f2) {
        this.d = ay0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ay0 ay0Var = this.d;
        sx0 sx0Var = ay0Var.E;
        xx0 xx0Var = ay0Var.Y;
        rx0 rx0Var = ay0Var.x;
        ay0Var.j0 = false;
        boolean z = this.a;
        if (z) {
            rx0Var.setForceOffsetY(-ul.M(24.0f));
            rx0Var.setTopActionBarOffsetY(-ul.M(24.0f));
            rx0Var.setSwipeOffsetY(0.0f);
            f = ay0Var.i0;
        } else {
            ay0Var.I();
            ay0Var.L();
            float M = ul.M(24.0f);
            float f2 = this.b;
            rx0Var.setForceOffsetY(f2 - M);
            rx0Var.setTopActionBarOffsetY(f2 - ul.M(24.0f));
            rx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - ay0Var.i0;
        }
        ay0Var.h0 = f;
        xx0Var.setAlpha(1.0f - f);
        xx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ay0Var.h0);
        ay0Var.o0.setAlpha(ay0Var.h0);
        if (z) {
            xx0Var.setVisibility(8);
        }
        rx0Var.setSwipeOffsetAnimationDisallowed(false);
        rx0Var.setTranslationX(ul.T1(this.c, 0.0f, ay0Var.i0));
        ay0Var.n0.setTranslationX(0.0f);
        ay0Var.f.invalidate();
        sx0Var.setViewPortHeightOffset(0.0f);
        sx0Var.l(true, true);
        ay0Var.H();
    }
}
