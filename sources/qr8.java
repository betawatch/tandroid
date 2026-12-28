// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr8 b;

    public /* synthetic */ qr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                tr8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr8Var.c(true);
                break;
            default:
                tr8Var.getClass();
                tr8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr8Var.c(true);
                break;
        }
    }
}
