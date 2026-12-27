// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv8 b;

    public /* synthetic */ av8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.getClass();
                cv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.invalidate();
                break;
            default:
                cv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.invalidate();
                break;
        }
    }
}
