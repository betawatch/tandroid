// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu8 b;

    public /* synthetic */ bu8(fu8 fu8Var, byte b) {
        this.a = b;
        this.b = fu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fu8 fu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fu8Var.E2.getLayoutParams().height = bm.X1(floatValue, fu8Var.F2[0].getHeight(), fu8Var.F2[1].getHeight());
                fu8Var.E2.requestLayout();
                break;
            default:
                fu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fu8Var.c.invalidate();
                break;
        }
    }
}
