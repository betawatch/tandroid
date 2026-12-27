// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox7 b;

    public /* synthetic */ nx7(ox7 ox7Var, byte b) {
        this.a = b;
        this.b = ox7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ox7 ox7Var = this.b;
        switch (b) {
            case 0:
                ox7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ox7Var.n = floatValue;
                View view = ox7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - ox7Var.n);
                view.setScaleY(1.0f - ox7Var.n);
                ox7Var.c.setColorFilter(new PorterDuffColorFilter(gr2.f(ox7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                ox7Var.a.invalidate();
                break;
        }
    }
}
