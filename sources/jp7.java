// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;

    public /* synthetic */ jp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq7Var.g1();
                break;
            default:
                gq7Var.I0();
                break;
        }
    }
}
