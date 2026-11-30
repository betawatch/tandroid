// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ ag9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                eh9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eh9Var.t0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eh9Var.U = floatValue;
                eh9Var.S.setAlpha(floatValue);
                eh9Var.S.setScaleX(hl.S1(0.6f, 1.0f, floatValue));
                eh9Var.S.setScaleY(hl.S1(0.6f, 1.0f, floatValue));
                eh9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) eh9Var.S.getLayoutParams();
                layoutParams.rightMargin = hl.V1(floatValue, -eh9Var.S.getMeasuredWidth(), hl.M(-4.0f));
                eh9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
