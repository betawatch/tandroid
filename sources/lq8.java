// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq8 b;

    public /* synthetic */ lq8(pq8 pq8Var, byte b) {
        this.a = b;
        this.b = pq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pq8 pq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq8Var.E2.getLayoutParams().height = ol.V1(floatValue, pq8Var.F2[0].getHeight(), pq8Var.F2[1].getHeight());
                pq8Var.E2.requestLayout();
                break;
            default:
                pq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq8Var.c.invalidate();
                break;
        }
    }
}
