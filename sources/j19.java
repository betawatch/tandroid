// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j19 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n19 b;

    public /* synthetic */ j19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n19Var.H2.getLayoutParams().height = cn.Y1(floatValue, n19Var.I2[0].getHeight(), n19Var.I2[1].getHeight());
                n19Var.H2.requestLayout();
                break;
            default:
                n19Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n19Var.c.invalidate();
                break;
        }
    }
}
