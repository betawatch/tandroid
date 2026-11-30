// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo8 b;

    public /* synthetic */ so8(wo8 wo8Var, byte b) {
        this.a = b;
        this.b = wo8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wo8 wo8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo8Var.I2.getLayoutParams().height = hl.V1(floatValue, wo8Var.J2[0].getHeight(), wo8Var.J2[1].getHeight());
                wo8Var.I2.requestLayout();
                break;
            default:
                wo8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo8Var.c.invalidate();
                break;
        }
    }
}
