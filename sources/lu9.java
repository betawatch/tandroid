// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou9 b;

    public /* synthetic */ lu9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                ou9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ou9Var.g();
                break;
            default:
                ou9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ou9Var.g();
                break;
        }
    }
}
