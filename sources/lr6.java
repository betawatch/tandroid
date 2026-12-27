// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu6 b;

    public /* synthetic */ lr6(vu6 vu6Var, byte b) {
        this.a = b;
        this.b = vu6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vu6 vu6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu6Var.c.setAlpha(floatValue);
                vu6Var.c.setTranslationY((1.0f - floatValue) * an.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu6Var.c.setAlpha(floatValue2);
                vu6Var.c.setTranslationY((1.0f - floatValue2) * an.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                vu6Var.Z.setScaleX(f);
                vu6Var.Z.setScaleY(f);
                vu6Var.Z.setAlpha(floatValue3);
                break;
        }
    }
}
