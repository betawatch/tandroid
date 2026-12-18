// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw7 b;

    public /* synthetic */ gw7(hw7 hw7Var, byte b) {
        this.a = b;
        this.b = hw7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw7 hw7Var = this.b;
        switch (b) {
            case 0:
                hw7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw7Var.n = floatValue;
                View view = hw7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - hw7Var.n);
                view.setScaleY(1.0f - hw7Var.n);
                hw7Var.c.setColorFilter(new PorterDuffColorFilter(lq2.f(hw7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                hw7Var.a.invalidate();
                break;
        }
    }
}
