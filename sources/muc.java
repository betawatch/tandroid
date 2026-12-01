// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class muc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;

    public /* synthetic */ muc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                cwcVar.R0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                cwcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cwcVar.a1();
                break;
        }
    }
}
