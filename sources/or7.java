// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class or7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pr7 b;

    public /* synthetic */ or7(pr7 pr7Var, byte b) {
        this.a = b;
        this.b = pr7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pr7 pr7Var = this.b;
        switch (b) {
            case 0:
                pr7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pr7Var.n = floatValue;
                View view = pr7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - pr7Var.n);
                view.setScaleY(1.0f - pr7Var.n);
                pr7Var.c.setColorFilter(new PorterDuffColorFilter(so2.f(pr7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                pr7Var.a.invalidate();
                break;
        }
    }
}
