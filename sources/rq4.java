// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq4 b;

    public /* synthetic */ rq4(tq4 tq4Var, byte b) {
        this.a = b;
        this.b = tq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tq4 tq4Var = this.b;
        switch (b) {
            case 0:
                tq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tq4Var.invalidate();
                break;
            case 1:
                tq4Var.getClass();
                tq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                tq4Var.invalidate();
                break;
            default:
                tq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tq4Var.invalidate();
                break;
        }
    }
}
