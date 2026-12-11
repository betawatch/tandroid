// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fp7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp7 b;

    public /* synthetic */ fp7(gp7 gp7Var, byte b) {
        this.a = b;
        this.b = gp7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gp7 gp7Var = this.b;
        switch (b) {
            case 0:
                gp7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gp7Var.n = floatValue;
                View view = gp7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - gp7Var.n);
                view.setScaleY(1.0f - gp7Var.n);
                gp7Var.c.setColorFilter(new PorterDuffColorFilter(vo2.f(gp7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                gp7Var.a.invalidate();
                break;
        }
    }
}
