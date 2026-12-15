// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class as8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds8 b;

    public /* synthetic */ as8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ds8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds8Var.c(true);
                break;
            default:
                ds8Var.getClass();
                ds8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds8Var.c(true);
                break;
        }
    }
}
