// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl6 b;

    public /* synthetic */ ki6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl6Var.c.setAlpha(floatValue);
                tl6Var.c.setTranslationY((1.0f - floatValue) * pm.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl6Var.c.setAlpha(floatValue2);
                tl6Var.c.setTranslationY((1.0f - floatValue2) * pm.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                tl6Var.Z.setScaleX(f);
                tl6Var.Z.setScaleY(f);
                tl6Var.Z.setAlpha(floatValue3);
                break;
        }
    }
}
