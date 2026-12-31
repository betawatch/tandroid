// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class em3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm3 b;

    public /* synthetic */ em3(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                gm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm3Var.requestLayout();
                au2 au2Var = gm3Var.c;
                if (au2Var != null) {
                    au2Var.accept(Float.valueOf(gm3Var.a));
                    break;
                }
                break;
            default:
                gm3Var.getClass();
                gm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm3Var.requestLayout();
                au2 au2Var2 = gm3Var.c;
                if (au2Var2 != null) {
                    au2Var2.accept(Float.valueOf(gm3Var.a));
                    break;
                }
                break;
        }
    }
}
