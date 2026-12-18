// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class gy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ty0 f;

    public gy0(ty0 ty0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = ty0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ty0 ty0Var = this.f;
        ly0 ly0Var = ty0Var.H;
        qy0 qy0Var = ty0Var.b0;
        ky0 ky0Var = ty0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ty0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        ty0Var.k0 = floatValue;
        qy0Var.setAlpha(1.0f - floatValue);
        qy0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ty0Var.k0);
        float f = this.b;
        float f2 = ty0Var.l0;
        float f3 = this.c;
        ky0Var.setTranslationY(cm.U1(f, f3, f2));
        ky0Var.setTranslationX(cm.U1(this.d, 0.0f, ty0Var.l0));
        ty0Var.q0.setTranslationX(cm.U1(this.e, 0.0f, ty0Var.l0));
        ty0Var.r0.setAlpha(ty0Var.k0);
        ty0Var.f.invalidate();
        ly0Var.setViewPortHeightOffset(ky0Var.getTranslationY() - f3);
        ly0Var.l(false, false);
        ty0Var.H();
    }
}
