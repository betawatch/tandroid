// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class kc8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd8 b;

    public /* synthetic */ kc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.h2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zd8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zd8Var.T2 = floatValue;
                zd8Var.R2.setTransitionProgress(floatValue);
                break;
            default:
                zd8Var.x0(valueAnimator);
                break;
        }
    }
}
