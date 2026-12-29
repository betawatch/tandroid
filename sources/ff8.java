// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ff8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    public /* synthetic */ ff8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                tg8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg8Var.X2 = floatValue;
                tg8Var.V2.setTransitionProgress(floatValue);
                break;
            default:
                tg8Var.x0(valueAnimator);
                break;
        }
    }
}
