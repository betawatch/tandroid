// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gp9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;

    public /* synthetic */ gp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wp9Var.B0();
                wp9Var.Q.setTranslationX(bm.X1(wp9Var.J, wp9Var.H[0] - wp9Var.I[0], 0));
                wp9Var.Q.setTranslationY(bm.X1(wp9Var.J, wp9Var.H[1] - wp9Var.I[1], 0));
                wp9Var.P.invalidate();
                break;
            default:
                wp9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wp9Var.d0();
                break;
        }
    }
}
