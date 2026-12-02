// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ mp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq7Var.w1();
                break;
            default:
                hq7Var.P0();
                break;
        }
    }
}
