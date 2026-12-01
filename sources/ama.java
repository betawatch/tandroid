// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ama implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zma b;
    public final /* synthetic */ eoa c;

    public /* synthetic */ ama(eoa eoaVar, zma zmaVar, byte b) {
        this.a = b;
        this.c = eoaVar;
        this.b = zmaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zma zmaVar = this.b;
        eoa eoaVar = this.c;
        switch (b) {
            case 0:
                eoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                break;
            default:
                eoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                break;
        }
    }
}
