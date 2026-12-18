// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw9 b;

    public /* synthetic */ dw9(tw9 tw9Var, byte b) {
        this.a = b;
        this.b = tw9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                tw9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tw9Var.I0();
                tw9Var.T.setTranslationX(cm.X1(tw9Var.M, tw9Var.K[0] - tw9Var.L[0], 0));
                tw9Var.T.setTranslationY(cm.X1(tw9Var.M, tw9Var.K[1] - tw9Var.L[1], 0));
                tw9Var.S.invalidate();
                break;
            default:
                tw9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tw9Var.j0();
                break;
        }
    }
}
