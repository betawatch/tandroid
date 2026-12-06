// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im6 b;

    public /* synthetic */ bj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im6Var.c.setAlpha(floatValue);
                im6Var.c.setTranslationY((1.0f - floatValue) * ul.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im6Var.c.setAlpha(floatValue2);
                im6Var.c.setTranslationY((1.0f - floatValue2) * ul.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                im6Var.W.setScaleX(f);
                im6Var.W.setScaleY(f);
                im6Var.W.setAlpha(floatValue3);
                break;
        }
    }
}
