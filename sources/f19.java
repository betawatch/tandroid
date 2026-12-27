// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f19 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j19 b;

    public /* synthetic */ f19(j19 j19Var, byte b) {
        this.a = b;
        this.b = j19Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j19 j19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j19Var.H2.getLayoutParams().height = an.Y1(floatValue, j19Var.I2[0].getHeight(), j19Var.I2[1].getHeight());
                j19Var.H2.requestLayout();
                break;
            default:
                j19Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j19Var.c.invalidate();
                break;
        }
    }
}
