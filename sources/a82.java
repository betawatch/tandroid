// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a82 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v82 b;

    public /* synthetic */ a82(v82 v82Var, byte b) {
        this.a = b;
        this.b = v82Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                v82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
