// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq7 b;

    public /* synthetic */ eq7(fq7 fq7Var, byte b) {
        this.a = b;
        this.b = fq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fq7 fq7Var = this.b;
        switch (b) {
            case 0:
                fq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq7Var.n = floatValue;
                View view = fq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - fq7Var.n);
                view.setScaleY(1.0f - fq7Var.n);
                fq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(fq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                fq7Var.a.invalidate();
                break;
        }
    }
}
