// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx7 b;

    public /* synthetic */ rx7(sx7 sx7Var, byte b) {
        this.a = b;
        this.b = sx7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                sx7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sx7Var.n = floatValue;
                View view = sx7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - sx7Var.n);
                view.setScaleY(1.0f - sx7Var.n);
                sx7Var.c.setColorFilter(new PorterDuffColorFilter(or2.f(sx7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                sx7Var.a.invalidate();
                break;
        }
    }
}
