// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;

    public /* synthetic */ cs7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zs7Var.e2();
                break;
            default:
                zs7Var.p1();
                break;
        }
    }
}
