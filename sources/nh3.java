// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh3 b;

    public /* synthetic */ nh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 0:
                xh3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3Var.invalidate();
                break;
            case 1:
                xh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3Var.invalidate();
                break;
            default:
                xh3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3Var.invalidate();
                break;
        }
    }
}
