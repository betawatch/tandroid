// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p72 b;

    public /* synthetic */ l72(p72 p72Var, byte b) {
        this.a = b;
        this.b = p72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p72 p72Var = this.b;
        switch (b) {
            case 0:
                p72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p72Var.invalidate();
                break;
            default:
                p72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p72Var.invalidate();
                break;
        }
    }
}
