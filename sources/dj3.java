// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ dj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.U4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                am3Var.a5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                am3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
