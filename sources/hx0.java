// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class hx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ux0 f;

    public hx0(ux0 ux0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = ux0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ux0 ux0Var = this.f;
        mx0 mx0Var = ux0Var.E;
        rx0 rx0Var = ux0Var.Y;
        lx0 lx0Var = ux0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ux0Var.i0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        ux0Var.h0 = floatValue;
        rx0Var.setAlpha(1.0f - floatValue);
        rx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ux0Var.h0);
        float f = this.b;
        float f2 = ux0Var.i0;
        float f3 = this.c;
        lx0Var.setTranslationY(ol.S1(f, f3, f2));
        lx0Var.setTranslationX(ol.S1(this.d, 0.0f, ux0Var.i0));
        ux0Var.n0.setTranslationX(ol.S1(this.e, 0.0f, ux0Var.i0));
        ux0Var.o0.setAlpha(ux0Var.h0);
        ux0Var.f.invalidate();
        mx0Var.setViewPortHeightOffset(lx0Var.getTranslationY() - f3);
        mx0Var.l(false, false);
        ux0Var.H();
    }
}
