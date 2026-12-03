// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oma implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nna b;
    public final /* synthetic */ toa c;

    public /* synthetic */ oma(toa toaVar, nna nnaVar, byte b) {
        this.a = b;
        this.c = toaVar;
        this.b = nnaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nna nnaVar = this.b;
        toa toaVar = this.c;
        switch (b) {
            case 0:
                toaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nnaVar.h.invalidate();
                break;
            default:
                toaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nnaVar.h.invalidate();
                break;
        }
    }
}
