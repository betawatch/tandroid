// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no6 b;

    public /* synthetic */ gl6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no6Var.c.setAlpha(floatValue);
                no6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no6Var.c.setAlpha(floatValue2);
                no6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                no6Var.W.setScaleX(f);
                no6Var.W.setScaleY(f);
                no6Var.W.setAlpha(floatValue3);
                break;
        }
    }
}
