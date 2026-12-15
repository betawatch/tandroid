// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w78 b;

    public /* synthetic */ l78(w78 w78Var, byte b) {
        this.a = b;
        this.b = w78Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w78 w78Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w78Var.b0 = floatValue;
                w78Var.h(floatValue);
                w78Var.setAlpha(w78Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = w78Var.e;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = w78Var.x;
                textView.setScaleX(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, floatValue2));
                w78Var.s.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
