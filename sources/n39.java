// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class n39 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s39 b;

    public /* synthetic */ n39(s39 s39Var, byte b) {
        this.a = b;
        this.b = s39Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s39 s39Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s39Var.R = floatValue;
                s39Var.r.setUseGyroscope(floatValue);
                break;
            default:
                s39Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s39Var.e();
                break;
        }
    }
}
