// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ jq7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kq7Var.n = floatValue;
                View view = kq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - kq7Var.n);
                view.setScaleY(1.0f - kq7Var.n);
                kq7Var.c.setColorFilter(new PorterDuffColorFilter(ro2.f(kq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                kq7Var.a.invalidate();
                break;
        }
    }
}
