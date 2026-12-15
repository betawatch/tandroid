// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv9 b;

    public /* synthetic */ hv9(kv9 kv9Var, byte b) {
        this.a = b;
        this.b = kv9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kv9 kv9Var = this.b;
        switch (b) {
            case 0:
                kv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kv9Var.g();
                break;
            default:
                kv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kv9Var.g();
                break;
        }
    }
}
