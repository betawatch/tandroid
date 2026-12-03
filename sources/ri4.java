// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi4 b;

    public /* synthetic */ ri4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                yi4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi4Var.invalidate();
                break;
            default:
                yi4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi4Var.invalidate();
                break;
        }
    }
}
