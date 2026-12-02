// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class trb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ urb b;

    public /* synthetic */ trb(urb urbVar, byte b) {
        this.a = b;
        this.b = urbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        urb urbVar = this.b;
        switch (b) {
            case 0:
                urbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.invalidate();
                break;
            case 1:
                urbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.invalidate();
                break;
            case 2:
                urbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.s = floatValue;
                urbVar.x = (int) ((urbVar.h * floatValue) + 0.0f);
                urbVar.invalidate();
                break;
            default:
                urbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.y = urbVar.r + ((int) Math.ceil((urbVar.n - r0) * r4));
                urbVar.invalidate();
                break;
        }
    }
}
