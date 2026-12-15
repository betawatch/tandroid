// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en8 b;

    public /* synthetic */ cn8(en8 en8Var, byte b) {
        this.a = b;
        this.b = en8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                en8Var.getClass();
                en8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en8Var.invalidate();
                break;
            default:
                en8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en8Var.invalidate();
                break;
        }
    }
}
