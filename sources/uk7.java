// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class uk7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk7 b;

    public /* synthetic */ uk7(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                vk7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vk7Var.n = floatValue;
                View view = vk7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - vk7Var.n);
                view.setScaleY(1.0f - vk7Var.n);
                vk7Var.c.setColorFilter(new PorterDuffColorFilter(im2.f(vk7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                vk7Var.a.invalidate();
                break;
        }
    }
}
