// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class px0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ cy0 f;

    public px0(cy0 cy0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = cy0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        cy0 cy0Var = this.f;
        ux0 ux0Var = cy0Var.H;
        zx0 zx0Var = cy0Var.b0;
        tx0 tx0Var = cy0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        cy0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        cy0Var.k0 = floatValue;
        zx0Var.setAlpha(1.0f - floatValue);
        zx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * cy0Var.k0);
        float f = this.b;
        float f2 = cy0Var.l0;
        float f3 = this.c;
        tx0Var.setTranslationY(pm.V1(f, f3, f2));
        tx0Var.setTranslationX(pm.V1(this.d, 0.0f, cy0Var.l0));
        cy0Var.q0.setTranslationX(pm.V1(this.e, 0.0f, cy0Var.l0));
        cy0Var.r0.setAlpha(cy0Var.k0);
        cy0Var.f.invalidate();
        ux0Var.setViewPortHeightOffset(tx0Var.getTranslationY() - f3);
        ux0Var.l(false, false);
        cy0Var.H();
    }
}
