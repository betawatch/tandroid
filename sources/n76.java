// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n76 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q76 b;
    public final /* synthetic */ p76 c;

    public /* synthetic */ n76(q76 q76Var, p76 p76Var, byte b) {
        this.a = b;
        this.b = q76Var;
        this.c = p76Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p76 p76Var = this.c;
        q76 q76Var = this.b;
        switch (b) {
            case 0:
                p76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q76Var.invalidate();
                break;
            default:
                q76Var.getClass();
                p76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q76Var.invalidate();
                break;
        }
    }
}
