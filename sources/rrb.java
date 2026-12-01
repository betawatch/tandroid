// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rrb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ srb b;

    public /* synthetic */ rrb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                srbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.invalidate();
                break;
            case 1:
                srbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.invalidate();
                break;
            case 2:
                srbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.s = floatValue;
                srbVar.x = (int) ((srbVar.h * floatValue) + 0.0f);
                srbVar.invalidate();
                break;
            default:
                srbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.y = srbVar.r + ((int) Math.ceil((srbVar.n - r0) * r4));
                srbVar.invalidate();
                break;
        }
    }
}
