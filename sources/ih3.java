// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh3 b;

    public /* synthetic */ ih3(sh3 sh3Var, byte b) {
        this.a = b;
        this.b = sh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sh3 sh3Var = this.b;
        switch (b) {
            case 0:
                sh3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3Var.invalidate();
                break;
            case 1:
                sh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3Var.invalidate();
                break;
            default:
                sh3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3Var.invalidate();
                break;
        }
    }
}
