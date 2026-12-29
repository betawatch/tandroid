// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv8 b;

    public /* synthetic */ mv8(pv8 pv8Var, byte b) {
        this.a = b;
        this.b = pv8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pv8 pv8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv8Var.H2.getLayoutParams().height = nm.Y1(floatValue, pv8Var.I2[0].getHeight(), pv8Var.I2[1].getHeight());
                pv8Var.H2.requestLayout();
                break;
            default:
                pv8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv8Var.c.invalidate();
                break;
        }
    }
}
