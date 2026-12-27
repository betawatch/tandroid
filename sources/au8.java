// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu8 b;

    public /* synthetic */ au8(cu8 cu8Var, byte b) {
        this.a = b;
        this.b = cu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cu8 cu8Var = this.b;
        switch (b) {
            case 0:
                cu8Var.getClass();
                cu8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu8Var.invalidate();
                break;
            default:
                cu8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu8Var.invalidate();
                break;
        }
    }
}
