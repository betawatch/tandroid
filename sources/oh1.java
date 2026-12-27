// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph1 b;

    public /* synthetic */ oh1(ph1 ph1Var, byte b) {
        this.a = b;
        this.b = ph1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ph1 ph1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ph1Var.n = floatValue;
                ph1Var.f.setTranslationX(floatValue * an.M(16.0f));
                ph1Var.d.setAlpha(ph1Var.n);
                break;
            default:
                ph1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = fqd.t6;
                bqd bqdVar = ph1Var.b;
                int f = fr2.f(ph1Var.J, fqd.u0(i, bqdVar), fqd.u0(fqd.h6, bqdVar));
                ph1Var.e.b(f);
                ph1Var.f.setTextColor(f);
                break;
        }
    }
}
