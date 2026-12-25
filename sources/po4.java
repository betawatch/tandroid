// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class po4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo4 b;

    public /* synthetic */ po4(xo4 xo4Var, byte b) {
        this.a = b;
        this.b = xo4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xo4 xo4Var = this.b;
        switch (b) {
            case 0:
                xo4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo4Var.invalidate();
                break;
            default:
                xo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo4Var.invalidate();
                break;
        }
    }
}
