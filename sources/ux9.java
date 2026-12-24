// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ux9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly9 b;

    public /* synthetic */ ux9(ly9 ly9Var, byte b) {
        this.a = b;
        this.b = ly9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                ly9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly9Var.I0();
                ly9Var.T.setTranslationX(cn.Y1(ly9Var.M, ly9Var.K[0] - ly9Var.L[0], 0));
                ly9Var.T.setTranslationY(cn.Y1(ly9Var.M, ly9Var.K[1] - ly9Var.L[1], 0));
                ly9Var.S.invalidate();
                break;
            default:
                ly9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly9Var.j0();
                break;
        }
    }
}
