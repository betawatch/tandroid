// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr8 b;

    public /* synthetic */ ur8(xr8 xr8Var, byte b) {
        this.a = b;
        this.b = xr8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xr8 xr8Var = this.b;
        switch (b) {
            case 0:
                xr8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xr8Var.c(true);
                break;
            default:
                xr8Var.getClass();
                xr8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xr8Var.c(true);
                break;
        }
    }
}
