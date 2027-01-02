// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg4 b;

    public /* synthetic */ pg4(wg4 wg4Var, byte b) {
        this.a = b;
        this.b = wg4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wg4 wg4Var = this.b;
        switch (b) {
            case 0:
                wg4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg4Var.invalidate();
                break;
            default:
                wg4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg4Var.invalidate();
                break;
        }
    }
}
