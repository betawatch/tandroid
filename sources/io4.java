// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo4 b;

    public /* synthetic */ io4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                qo4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.invalidate();
                break;
            default:
                qo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.invalidate();
                break;
        }
    }
}
