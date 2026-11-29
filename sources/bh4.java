// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih4 b;

    public /* synthetic */ bh4(ih4 ih4Var, byte b) {
        this.a = b;
        this.b = ih4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ih4 ih4Var = this.b;
        switch (b) {
            case 0:
                ih4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var.invalidate();
                break;
            default:
                ih4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var.invalidate();
                break;
        }
    }
}
