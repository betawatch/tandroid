// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu8 b;

    public /* synthetic */ du8(hu8 hu8Var, byte b) {
        this.a = b;
        this.b = hu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hu8 hu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hu8Var.E2.getLayoutParams().height = bm.X1(floatValue, hu8Var.F2[0].getHeight(), hu8Var.F2[1].getHeight());
                hu8Var.E2.requestLayout();
                break;
            default:
                hu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hu8Var.c.invalidate();
                break;
        }
    }
}
