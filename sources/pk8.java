// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pk8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ pk8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                fm8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm8Var.X2 = floatValue;
                fm8Var.V2.setTransitionProgress(floatValue);
                break;
            default:
                fm8Var.x0(valueAnimator);
                break;
        }
    }
}
