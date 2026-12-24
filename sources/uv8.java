// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv8 b;

    public /* synthetic */ uv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.E2.getLayoutParams().height = bm.Y1(floatValue, yv8Var.F2[0].getHeight(), yv8Var.F2[1].getHeight());
                yv8Var.E2.requestLayout();
                break;
            default:
                yv8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.c.invalidate();
                break;
        }
    }
}
