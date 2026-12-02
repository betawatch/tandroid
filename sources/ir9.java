// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr9 b;

    public /* synthetic */ ir9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lr9 lr9Var = this.b;
        switch (b) {
            case 0:
                lr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lr9Var.g();
                break;
            default:
                lr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lr9Var.g();
                break;
        }
    }
}
