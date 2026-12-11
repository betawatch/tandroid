// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;

    public /* synthetic */ pr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ms7Var.g2();
                break;
            default:
                ms7Var.r1();
                break;
        }
    }
}
