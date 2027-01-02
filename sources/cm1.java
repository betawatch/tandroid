// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ cm1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.od();
                break;
            case 1:
                ku1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.W7();
                break;
            case 2:
                ku1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.W7();
                break;
            case 3:
                ku1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.od();
                break;
            default:
                ku1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it1 it1Var = ku1Var.q1;
                if (it1Var != null) {
                    it1Var.invalidate();
                    ku1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
