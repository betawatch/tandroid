// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im8 b;

    public /* synthetic */ gm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                im8Var.getClass();
                im8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im8Var.invalidate();
                break;
            default:
                im8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im8Var.invalidate();
                break;
        }
    }
}
