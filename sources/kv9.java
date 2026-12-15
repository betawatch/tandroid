// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv9 b;

    public /* synthetic */ kv9(nv9 nv9Var, byte b) {
        this.a = b;
        this.b = nv9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nv9 nv9Var = this.b;
        switch (b) {
            case 0:
                nv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv9Var.g();
                break;
            default:
                nv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv9Var.g();
                break;
        }
    }
}
