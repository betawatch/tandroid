// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov9 b;

    public /* synthetic */ lv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                ov9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov9Var.g();
                break;
            default:
                ov9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov9Var.g();
                break;
        }
    }
}
