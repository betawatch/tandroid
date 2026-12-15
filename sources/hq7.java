// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq7 b;

    public /* synthetic */ hq7(iq7 iq7Var, byte b) {
        this.a = b;
        this.b = iq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iq7 iq7Var = this.b;
        switch (b) {
            case 0:
                iq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iq7Var.n = floatValue;
                View view = iq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - iq7Var.n);
                view.setScaleY(1.0f - iq7Var.n);
                iq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(iq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                iq7Var.a.invalidate();
                break;
        }
    }
}
