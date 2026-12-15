// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ep9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up9 b;

    public /* synthetic */ ep9(up9 up9Var, byte b) {
        this.a = b;
        this.b = up9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        up9 up9Var = this.b;
        switch (b) {
            case 0:
                up9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up9Var.B0();
                up9Var.Q.setTranslationX(bm.X1(up9Var.J, up9Var.H[0] - up9Var.I[0], 0));
                up9Var.Q.setTranslationY(bm.X1(up9Var.J, up9Var.H[1] - up9Var.I[1], 0));
                up9Var.P.invalidate();
                break;
            default:
                up9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up9Var.d0();
                break;
        }
    }
}
