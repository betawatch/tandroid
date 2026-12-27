// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bd9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd9 b;

    public /* synthetic */ bd9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd9Var.U = floatValue;
                gd9Var.r.setUseGyroscope(floatValue);
                break;
            default:
                gd9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd9Var.e();
                break;
        }
    }
}
