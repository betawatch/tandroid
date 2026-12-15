// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ m61(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                o61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                o61Var.invalidate();
                break;
            case 1:
                o61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                break;
            case 2:
                o61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                break;
            case 3:
                o61Var.getClass();
                o61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                break;
            default:
                o61Var.getClass();
                o61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                break;
        }
    }
}
