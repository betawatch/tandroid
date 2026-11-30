// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cl7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl7 b;

    public /* synthetic */ cl7(dl7 dl7Var, byte b) {
        this.a = b;
        this.b = dl7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dl7 dl7Var = this.b;
        switch (b) {
            case 0:
                dl7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl7Var.n = floatValue;
                View view = dl7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - dl7Var.n);
                view.setScaleY(1.0f - dl7Var.n);
                dl7Var.c.setColorFilter(new PorterDuffColorFilter(en2.f(dl7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                dl7Var.a.invalidate();
                break;
        }
    }
}
