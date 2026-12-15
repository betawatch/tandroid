// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko6 b;

    public /* synthetic */ dl6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko6Var.c.setAlpha(floatValue);
                ko6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko6Var.c.setAlpha(floatValue2);
                ko6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                ko6Var.W.setScaleX(f);
                ko6Var.W.setScaleY(f);
                ko6Var.W.setAlpha(floatValue3);
                break;
        }
    }
}
