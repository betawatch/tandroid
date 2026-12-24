// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak4 b;

    public /* synthetic */ tj4(ak4 ak4Var, byte b) {
        this.a = b;
        this.b = ak4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ak4 ak4Var = this.b;
        switch (b) {
            case 0:
                ak4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak4Var.invalidate();
                break;
            default:
                ak4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak4Var.invalidate();
                break;
        }
    }
}
