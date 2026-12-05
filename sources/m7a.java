// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7a b;

    public /* synthetic */ m7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                p7aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7aVar.W.i0.invalidate();
                break;
            case 1:
                p7aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7aVar.W.i0.invalidate();
                break;
            default:
                p7aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7aVar.W.i0.invalidate();
                break;
        }
    }
}
