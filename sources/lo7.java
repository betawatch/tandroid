// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class lo7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo7 b;

    public /* synthetic */ lo7(mo7 mo7Var, byte b) {
        this.a = b;
        this.b = mo7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mo7 mo7Var = this.b;
        switch (b) {
            case 0:
                mo7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo7Var.n = floatValue;
                View view = mo7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - mo7Var.n);
                view.setScaleY(1.0f - mo7Var.n);
                mo7Var.c.setColorFilter(new PorterDuffColorFilter(qo2.f(mo7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                mo7Var.a.invalidate();
                break;
        }
    }
}
