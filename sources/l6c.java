// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6c b;

    public /* synthetic */ l6c(n6c n6cVar, byte b) {
        this.a = b;
        this.b = n6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n6c n6cVar = this.b;
        switch (b) {
            case 0:
                n6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n6cVar.h();
                n6cVar.g();
                break;
            default:
                n6cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                n6cVar.h.invalidate();
                break;
        }
    }
}
