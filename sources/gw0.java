// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix0 b;

    public /* synthetic */ gw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                ix0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ix0Var.i();
                break;
            default:
                ix0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
