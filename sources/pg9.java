// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pg9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;

    public /* synthetic */ pg9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                ch9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ch9Var.I0();
                ch9Var.T.setTranslationX(pm.Y1(ch9Var.M, ch9Var.K[0] - ch9Var.L[0], 0));
                ch9Var.T.setTranslationY(pm.Y1(ch9Var.M, ch9Var.K[1] - ch9Var.L[1], 0));
                ch9Var.S.invalidate();
                break;
            default:
                ch9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ch9Var.i0();
                break;
        }
    }
}
