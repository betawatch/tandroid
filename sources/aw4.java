// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw4 b;

    public /* synthetic */ aw4(cw4 cw4Var, byte b) {
        this.a = b;
        this.b = cw4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cw4 cw4Var = this.b;
        switch (b) {
            case 0:
                cw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw4Var.invalidate();
                break;
            case 1:
                cw4Var.getClass();
                cw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                cw4Var.invalidate();
                break;
            default:
                cw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw4Var.invalidate();
                break;
        }
    }
}
