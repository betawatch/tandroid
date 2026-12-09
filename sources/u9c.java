// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9c b;

    public /* synthetic */ u9c(w9c w9cVar, byte b) {
        this.a = b;
        this.b = w9cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w9c w9cVar = this.b;
        switch (b) {
            case 0:
                w9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9cVar.h();
                w9cVar.g();
                break;
            default:
                w9cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                w9cVar.h.invalidate();
                break;
        }
    }
}
