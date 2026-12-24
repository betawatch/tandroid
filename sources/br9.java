// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class br9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr9 b;

    public /* synthetic */ br9(sr9 sr9Var, byte b) {
        this.a = b;
        this.b = sr9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sr9 sr9Var = this.b;
        switch (b) {
            case 0:
                sr9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr9Var.B0();
                sr9Var.Q.setTranslationX(bm.Y1(sr9Var.J, sr9Var.H[0] - sr9Var.I[0], 0));
                sr9Var.Q.setTranslationY(bm.Y1(sr9Var.J, sr9Var.H[1] - sr9Var.I[1], 0));
                sr9Var.P.invalidate();
                break;
            default:
                sr9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr9Var.c0();
                break;
        }
    }
}
