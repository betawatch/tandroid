// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g6a b;

    public /* synthetic */ d6a(g6a g6aVar, byte b) {
        this.a = b;
        this.b = g6aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g6a g6aVar = this.b;
        switch (b) {
            case 0:
                g6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6aVar.W.i0.invalidate();
                break;
            case 1:
                g6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6aVar.W.i0.invalidate();
                break;
            default:
                g6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6aVar.W.i0.invalidate();
                break;
        }
    }
}
