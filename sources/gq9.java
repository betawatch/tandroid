// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;

    public /* synthetic */ gq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jq9Var.g();
                break;
            default:
                jq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jq9Var.g();
                break;
        }
    }
}
