// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol8 b;

    public /* synthetic */ ll8(ol8 ol8Var, byte b) {
        this.a = b;
        this.b = ol8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ol8 ol8Var = this.b;
        switch (b) {
            case 0:
                ol8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ol8Var.c(true);
                break;
            default:
                ol8Var.getClass();
                ol8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ol8Var.c(true);
                break;
        }
    }
}
