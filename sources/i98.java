// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i98 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    public /* synthetic */ i98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                ya8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ya8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ya8Var.j3 = floatValue;
                ya8Var.h3.setTransitionProgress(floatValue);
                break;
            default:
                ya8Var.D0(valueAnimator);
                break;
        }
    }
}
