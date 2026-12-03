// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7c b;

    public /* synthetic */ b7c(d7c d7cVar, byte b) {
        this.a = b;
        this.b = d7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d7c d7cVar = this.b;
        switch (b) {
            case 0:
                no4 no4Var = d7cVar.f;
                no4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                no4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                no4Var.invalidate();
                break;
            default:
                d7cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d7cVar.h();
                break;
        }
    }
}
