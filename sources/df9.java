// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;

    public /* synthetic */ df9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                hg9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg9Var.u0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg9Var.U = floatValue;
                hg9Var.S.setAlpha(floatValue);
                hg9Var.S.setScaleX(hm.R1(0.6f, 1.0f, floatValue));
                hg9Var.S.setScaleY(hm.R1(0.6f, 1.0f, floatValue));
                hg9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) hg9Var.S.getLayoutParams();
                layoutParams.rightMargin = hm.U1(floatValue, -hg9Var.S.getMeasuredWidth(), hm.L(-4.0f));
                hg9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
