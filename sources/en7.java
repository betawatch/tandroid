// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class en7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn7 b;

    public /* synthetic */ en7(fn7 fn7Var, byte b) {
        this.a = b;
        this.b = fn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn7 fn7Var = this.b;
        switch (b) {
            case 0:
                fn7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn7Var.n = floatValue;
                View view = fn7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - fn7Var.n);
                view.setScaleY(1.0f - fn7Var.n);
                fn7Var.c.setColorFilter(new PorterDuffColorFilter(yn2.f(fn7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                fn7Var.a.invalidate();
                break;
        }
    }
}
