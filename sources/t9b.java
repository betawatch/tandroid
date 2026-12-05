// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9b b;

    public /* synthetic */ t9b(w9b w9bVar, byte b) {
        this.a = b;
        this.b = w9bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w9b w9bVar = this.b;
        switch (b) {
            case 0:
                w9bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9bVar.invalidate();
                break;
            case 1:
                w9bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                w9bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9bVar.invalidate();
                break;
        }
    }
}
