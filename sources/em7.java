// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class em7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm7 b;

    public /* synthetic */ em7(fm7 fm7Var, byte b) {
        this.a = b;
        this.b = fm7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fm7 fm7Var = this.b;
        switch (b) {
            case 0:
                fm7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm7Var.n = floatValue;
                View view = fm7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - fm7Var.n);
                view.setScaleY(1.0f - fm7Var.n);
                fm7Var.c.setColorFilter(new PorterDuffColorFilter(fn2.f(fm7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                fm7Var.a.invalidate();
                break;
        }
    }
}
