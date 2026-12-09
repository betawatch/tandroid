// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt8 b;

    public /* synthetic */ ht8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.E2.getLayoutParams().height = bm.X1(floatValue, lt8Var.F2[0].getHeight(), lt8Var.F2[1].getHeight());
                lt8Var.E2.requestLayout();
                break;
            default:
                lt8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.c.invalidate();
                break;
        }
    }
}
