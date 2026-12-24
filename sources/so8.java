// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo8 b;

    public /* synthetic */ so8(uo8 uo8Var, byte b) {
        this.a = b;
        this.b = uo8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uo8 uo8Var = this.b;
        switch (b) {
            case 0:
                uo8Var.getClass();
                uo8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo8Var.invalidate();
                break;
            default:
                uo8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo8Var.invalidate();
                break;
        }
    }
}
