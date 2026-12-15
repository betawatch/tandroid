// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu8 b;

    public /* synthetic */ au8(eu8 eu8Var, byte b) {
        this.a = b;
        this.b = eu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eu8 eu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu8Var.E2.getLayoutParams().height = bm.X1(floatValue, eu8Var.F2[0].getHeight(), eu8Var.F2[1].getHeight());
                eu8Var.E2.requestLayout();
                break;
            default:
                eu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu8Var.c.invalidate();
                break;
        }
    }
}
