// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn8 b;

    public /* synthetic */ pn8(sn8 sn8Var, byte b) {
        this.a = b;
        this.b = sn8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sn8 sn8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sn8Var.H2.getLayoutParams().height = pm.Y1(floatValue, sn8Var.I2[0].getHeight(), sn8Var.I2[1].getHeight());
                sn8Var.H2.requestLayout();
                break;
            default:
                sn8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sn8Var.c.invalidate();
                break;
        }
    }
}
