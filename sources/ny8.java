// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy8 b;

    public /* synthetic */ ny8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy8Var.invalidate();
                break;
            case 1:
                sy8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = sy8Var.J + bm.M(28.0f);
                float M2 = sy8Var.K + bm.M(52.0f);
                float f = sy8Var.E;
                sy8Var.H = M - (M * f);
                sy8Var.I = M2 - (f * M2);
                sy8Var.invalidate();
                break;
            case 2:
                sy8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                qy8 qy8Var = sy8Var.c;
                qy8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * sy8Var.F));
                qy8Var.requestLayout();
                break;
            default:
                sy8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy8Var.e();
                break;
        }
    }
}
