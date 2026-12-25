// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ez0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ rz0 f;

    public ez0(rz0 rz0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = rz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        rz0 rz0Var = this.f;
        jz0 jz0Var = rz0Var.H;
        oz0 oz0Var = rz0Var.b0;
        iz0 iz0Var = rz0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        rz0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        rz0Var.k0 = floatValue;
        oz0Var.setAlpha(1.0f - floatValue);
        oz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * rz0Var.k0);
        float f = this.b;
        float f2 = rz0Var.l0;
        float f3 = this.c;
        iz0Var.setTranslationY(cn.V1(f, f3, f2));
        iz0Var.setTranslationX(cn.V1(this.d, 0.0f, rz0Var.l0));
        rz0Var.q0.setTranslationX(cn.V1(this.e, 0.0f, rz0Var.l0));
        rz0Var.r0.setAlpha(rz0Var.k0);
        rz0Var.f.invalidate();
        jz0Var.setViewPortHeightOffset(iz0Var.getTranslationY() - f3);
        jz0Var.l(false, false);
        rz0Var.H();
    }
}
