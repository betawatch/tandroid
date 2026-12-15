// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;

    public /* synthetic */ fq7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq7Var.n = floatValue;
                View view = gq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - gq7Var.n);
                view.setScaleY(1.0f - gq7Var.n);
                gq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(gq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                gq7Var.a.invalidate();
                break;
        }
    }
}
