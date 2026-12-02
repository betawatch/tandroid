// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq8 b;

    public /* synthetic */ mq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq8Var.E2.getLayoutParams().height = ol.V1(floatValue, qq8Var.F2[0].getHeight(), qq8Var.F2[1].getHeight());
                qq8Var.E2.requestLayout();
                break;
            default:
                qq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq8Var.c.invalidate();
                break;
        }
    }
}
