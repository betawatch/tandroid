// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ pj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.U4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                om3Var.a5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                om3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
