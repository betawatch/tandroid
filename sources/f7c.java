// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7c b;

    public /* synthetic */ f7c(h7c h7cVar, byte b) {
        this.a = b;
        this.b = h7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h7c h7cVar = this.b;
        switch (b) {
            case 0:
                h7cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7cVar.h();
                h7cVar.g();
                break;
            default:
                h7cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                h7cVar.h.invalidate();
                break;
        }
    }
}
