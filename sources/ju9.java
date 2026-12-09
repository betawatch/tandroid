// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu9 b;

    public /* synthetic */ ju9(nu9 nu9Var, byte b) {
        this.a = b;
        this.b = nu9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nu9 nu9Var = this.b;
        switch (b) {
            case 0:
                nu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu9Var.g();
                break;
            default:
                nu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu9Var.g();
                break;
        }
    }
}
