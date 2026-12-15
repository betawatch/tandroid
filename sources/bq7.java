// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;

    public /* synthetic */ bq7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq7Var.n = floatValue;
                View view = cq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - cq7Var.n);
                view.setScaleY(1.0f - cq7Var.n);
                cq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(cq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                cq7Var.a.invalidate();
                break;
        }
    }
}
