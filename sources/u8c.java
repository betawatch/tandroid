// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u8c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8c b;

    public /* synthetic */ u8c(w8c w8cVar, byte b) {
        this.a = b;
        this.b = w8cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w8c w8cVar = this.b;
        switch (b) {
            case 0:
                w8cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w8cVar.h();
                w8cVar.g();
                break;
            default:
                w8cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                w8cVar.h.invalidate();
                break;
        }
    }
}
