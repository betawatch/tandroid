// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc b;

    public /* synthetic */ oc(sc scVar, byte b) {
        this.a = b;
        this.b = scVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sc scVar = this.b;
        switch (b) {
            case 0:
                scVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scVar.invalidate();
                break;
            case 1:
                scVar.f(valueAnimator);
                break;
            case 2:
                scVar.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                scVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
