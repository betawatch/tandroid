// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ xx0 f;

    public lx0(xx0 xx0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = xx0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        xx0 xx0Var = this.f;
        qx0 qx0Var = xx0Var.H;
        ux0 ux0Var = xx0Var.b0;
        px0 px0Var = xx0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xx0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        xx0Var.k0 = floatValue;
        ux0Var.setAlpha(1.0f - floatValue);
        ux0Var.setTranslationY((-a.getCurrentActionBarHeight()) * xx0Var.k0);
        float f = this.b;
        float f2 = xx0Var.l0;
        float f3 = this.c;
        px0Var.setTranslationY(pm.V1(f, f3, f2));
        px0Var.setTranslationX(pm.V1(this.d, 0.0f, xx0Var.l0));
        xx0Var.q0.setTranslationX(pm.V1(this.e, 0.0f, xx0Var.l0));
        xx0Var.r0.setAlpha(xx0Var.k0);
        xx0Var.f.invalidate();
        qx0Var.setViewPortHeightOffset(px0Var.getTranslationY() - f3);
        qx0Var.l(false, false);
        xx0Var.H();
    }
}
