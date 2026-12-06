// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk9 b;

    public /* synthetic */ lj9(pk9 pk9Var, byte b) {
        this.a = b;
        this.b = pk9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                pk9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pk9Var.u0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pk9Var.U = floatValue;
                pk9Var.S.setAlpha(floatValue);
                pk9Var.S.setScaleX(ul.T1(0.6f, 1.0f, floatValue));
                pk9Var.S.setScaleY(ul.T1(0.6f, 1.0f, floatValue));
                pk9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) pk9Var.S.getLayoutParams();
                layoutParams.rightMargin = ul.W1(floatValue, -pk9Var.S.getMeasuredWidth(), ul.M(-4.0f));
                pk9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
