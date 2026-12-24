// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p69 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u69 b;

    public /* synthetic */ p69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.R = floatValue;
                u69Var.r.setUseGyroscope(floatValue);
                break;
            default:
                u69Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.e();
                break;
        }
    }
}
