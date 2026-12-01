// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5a b;

    public /* synthetic */ n5a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                q5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.W.i0.invalidate();
                break;
            case 1:
                q5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.W.i0.invalidate();
                break;
            default:
                q5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.W.i0.invalidate();
                break;
        }
    }
}
