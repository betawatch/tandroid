// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j4c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4c b;

    public /* synthetic */ j4c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                l4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4cVar.h();
                l4cVar.g();
                break;
            default:
                l4cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                l4cVar.h.invalidate();
                break;
        }
    }
}
