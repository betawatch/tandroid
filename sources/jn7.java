// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jn7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn7 b;

    public /* synthetic */ jn7(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                kn7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kn7Var.n = floatValue;
                View view = kn7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - kn7Var.n);
                view.setScaleY(1.0f - kn7Var.n);
                kn7Var.c.setColorFilter(new PorterDuffColorFilter(en2.f(kn7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                kn7Var.a.invalidate();
                break;
        }
    }
}
