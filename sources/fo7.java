// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fo7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go7 b;

    public /* synthetic */ fo7(go7 go7Var, byte b) {
        this.a = b;
        this.b = go7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        go7 go7Var = this.b;
        switch (b) {
            case 0:
                go7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                go7Var.n = floatValue;
                View view = go7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - go7Var.n);
                view.setScaleY(1.0f - go7Var.n);
                go7Var.c.setColorFilter(new PorterDuffColorFilter(mo2.f(go7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                go7Var.a.invalidate();
                break;
        }
    }
}
