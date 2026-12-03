// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq4 b;

    public /* synthetic */ dq4(fq4 fq4Var, byte b) {
        this.a = b;
        this.b = fq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fq4 fq4Var = this.b;
        switch (b) {
            case 0:
                fq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq4Var.invalidate();
                break;
            case 1:
                fq4Var.getClass();
                fq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fq4Var.invalidate();
                break;
            default:
                fq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq4Var.invalidate();
                break;
        }
    }
}
