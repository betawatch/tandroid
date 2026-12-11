// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv8 b;

    public /* synthetic */ tv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                yv8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.invalidate();
                break;
            case 1:
                yv8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = yv8Var.J + am.M(28.0f);
                float M2 = yv8Var.K + am.M(52.0f);
                float f = yv8Var.E;
                yv8Var.H = M - (M * f);
                yv8Var.I = M2 - (f * M2);
                yv8Var.invalidate();
                break;
            case 2:
                yv8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (am.q.x - am.M(36.0f)) - am.M(52.0f);
                wv8 wv8Var = yv8Var.c;
                wv8Var.getLayoutParams().width = am.M(52.0f) + ((int) (M3 * yv8Var.F));
                wv8Var.requestLayout();
                break;
            default:
                yv8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.e();
                break;
        }
    }
}
