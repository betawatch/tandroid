// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx8 b;

    public /* synthetic */ jx8(sx8 sx8Var, byte b) {
        this.a = b;
        this.b = sx8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sx8 sx8Var = this.b;
        switch (b) {
            case 0:
                sx8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                sx8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
