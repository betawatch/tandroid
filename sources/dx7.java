// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dx7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex7 b;

    public /* synthetic */ dx7(ex7 ex7Var, byte b) {
        this.a = b;
        this.b = ex7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ex7 ex7Var = this.b;
        switch (b) {
            case 0:
                ex7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex7Var.n = floatValue;
                View view = ex7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - ex7Var.n);
                view.setScaleY(1.0f - ex7Var.n);
                ex7Var.c.setColorFilter(new PorterDuffColorFilter(mr2.f(ex7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                ex7Var.a.invalidate();
                break;
        }
    }
}
