// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s52 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w52 b;

    public /* synthetic */ s52(w52 w52Var, byte b) {
        this.a = b;
        this.b = w52Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w52 w52Var = this.b;
        switch (b) {
            case 0:
                w52Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w52Var.invalidate();
                break;
            default:
                w52Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w52Var.invalidate();
                break;
        }
    }
}
