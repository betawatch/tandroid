// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jr7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr7 b;

    public /* synthetic */ jr7(kr7 kr7Var, byte b) {
        this.a = b;
        this.b = kr7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
                kr7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr7Var.n = floatValue;
                View view = kr7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - kr7Var.n);
                view.setScaleY(1.0f - kr7Var.n);
                kr7Var.c.setColorFilter(new PorterDuffColorFilter(fp2.f(kr7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                kr7Var.a.invalidate();
                break;
        }
    }
}
