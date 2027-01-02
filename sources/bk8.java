// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk8 b;

    public /* synthetic */ bk8(gk8 gk8Var, byte b) {
        this.a = b;
        this.b = gk8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gk8 gk8Var = this.b;
        switch (b) {
            case 0:
                gk8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                gk8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
