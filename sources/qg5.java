// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg5 b;

    public /* synthetic */ qg5(wg5 wg5Var, byte b) {
        this.a = b;
        this.b = wg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg5Var.a0 = floatValue;
                wg5Var.b0.setAlpha(floatValue);
                wg5Var.a.invalidate();
                break;
            default:
                sg5 sg5Var = wg5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !wg5Var.I0) {
                    wg5Var.x0.setAlpha(1.0f);
                    wg5Var.I0 = true;
                    sg5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                wg5Var.x0.setRotationY(f);
                sg5Var.d.setRotationY(f);
                break;
        }
    }
}
