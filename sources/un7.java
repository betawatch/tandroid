// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class un7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vn7 b;

    public /* synthetic */ un7(vn7 vn7Var, byte b) {
        this.a = b;
        this.b = vn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vn7 vn7Var = this.b;
        switch (b) {
            case 0:
                vn7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn7Var.n = floatValue;
                View view = vn7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - vn7Var.n);
                view.setScaleY(1.0f - vn7Var.n);
                vn7Var.c.setColorFilter(new PorterDuffColorFilter(lo2.f(vn7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                vn7Var.a.invalidate();
                break;
        }
    }
}
