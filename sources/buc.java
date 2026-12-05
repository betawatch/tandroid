// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class buc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cuc b;

    public /* synthetic */ buc(cuc cucVar, byte b) {
        this.a = b;
        this.b = cucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cuc cucVar = this.b;
        switch (b) {
            case 0:
                cucVar.getClass();
                cucVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cucVar.a(cucVar.S, cucVar.T);
                break;
            default:
                cucVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cucVar.invalidate();
                break;
        }
    }
}
