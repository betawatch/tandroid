// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq8 b;

    public /* synthetic */ uq8(xq8 xq8Var, byte b) {
        this.a = b;
        this.b = xq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xq8 xq8Var = this.b;
        switch (b) {
            case 0:
                xq8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq8Var.c(true);
                break;
            default:
                xq8Var.getClass();
                xq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq8Var.c(true);
                break;
        }
    }
}
