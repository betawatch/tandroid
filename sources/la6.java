// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa6 b;
    public final /* synthetic */ na6 c;

    public /* synthetic */ la6(oa6 oa6Var, na6 na6Var, byte b) {
        this.a = b;
        this.b = oa6Var;
        this.c = na6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        na6 na6Var = this.c;
        oa6 oa6Var = this.b;
        switch (b) {
            case 0:
                na6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oa6Var.invalidate();
                break;
            default:
                oa6Var.getClass();
                na6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oa6Var.invalidate();
                break;
        }
    }
}
