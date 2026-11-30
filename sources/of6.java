// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;

    public /* synthetic */ of6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi6Var.c.setAlpha(floatValue);
                vi6Var.c.setTranslationY((1.0f - floatValue) * gl.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi6Var.c.setAlpha(floatValue2);
                vi6Var.c.setTranslationY((1.0f - floatValue2) * gl.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                vi6Var.W.setScaleX(f);
                vi6Var.W.setScaleY(f);
                vi6Var.W.setAlpha(floatValue3);
                break;
        }
    }
}
