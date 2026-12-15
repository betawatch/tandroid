// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv9 b;

    public /* synthetic */ nv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                qv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv9Var.g();
                break;
            default:
                qv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv9Var.g();
                break;
        }
    }
}
