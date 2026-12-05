// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu8 b;

    public /* synthetic */ ru8(wu8 wu8Var, byte b) {
        this.a = b;
        this.b = wu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wu8 wu8Var = this.b;
        switch (b) {
            case 0:
                wu8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu8Var.invalidate();
                break;
            case 1:
                wu8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = wu8Var.J + pl.M(28.0f);
                float M2 = wu8Var.K + pl.M(52.0f);
                float f = wu8Var.E;
                wu8Var.H = M - (M * f);
                wu8Var.I = M2 - (f * M2);
                wu8Var.invalidate();
                break;
            case 2:
                wu8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (pl.q.x - pl.M(36.0f)) - pl.M(52.0f);
                uu8 uu8Var = wu8Var.c;
                uu8Var.getLayoutParams().width = pl.M(52.0f) + ((int) (M3 * wu8Var.F));
                uu8Var.requestLayout();
                break;
            default:
                wu8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu8Var.e();
                break;
        }
    }
}
