// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0 b;

    public /* synthetic */ ly0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0Var.invalidate();
                break;
            case 1:
                sy0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                sy0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0Var.invalidate();
                break;
        }
    }
}
