// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d09 b;

    public /* synthetic */ a09(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                d09Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d09Var.c(true);
                break;
            default:
                d09Var.getClass();
                d09Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d09Var.c(true);
                break;
        }
    }
}
