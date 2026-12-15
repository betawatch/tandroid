// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io6 b;

    public /* synthetic */ bl6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io6Var.c.setAlpha(floatValue);
                io6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io6Var.c.setAlpha(floatValue2);
                io6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                io6Var.W.setScaleX(f);
                io6Var.W.setScaleY(f);
                io6Var.W.setAlpha(floatValue3);
                break;
        }
    }
}
