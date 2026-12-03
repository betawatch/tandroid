// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tn7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un7 b;

    public /* synthetic */ tn7(un7 un7Var, byte b) {
        this.a = b;
        this.b = un7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        un7 un7Var = this.b;
        switch (b) {
            case 0:
                un7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un7Var.n = floatValue;
                View view = un7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - un7Var.n);
                view.setScaleY(1.0f - un7Var.n);
                un7Var.c.setColorFilter(new PorterDuffColorFilter(lo2.f(un7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                un7Var.a.invalidate();
                break;
        }
    }
}
