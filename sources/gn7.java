// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;

    public /* synthetic */ gn7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                eo7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eo7Var.m2();
                break;
            default:
                eo7Var.v1();
                break;
        }
    }
}
