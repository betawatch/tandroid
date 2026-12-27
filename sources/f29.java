// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j29 b;

    public /* synthetic */ f29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.H2.getLayoutParams().height = an.Y1(floatValue, j29Var.I2[0].getHeight(), j29Var.I2[1].getHeight());
                j29Var.H2.requestLayout();
                break;
            default:
                j29Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.c.invalidate();
                break;
        }
    }
}
