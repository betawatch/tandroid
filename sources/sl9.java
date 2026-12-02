// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sl9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm9 b;

    public /* synthetic */ sl9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm9Var.A0();
                hm9Var.Q.setTranslationX(ol.V1(hm9Var.J, hm9Var.H[0] - hm9Var.I[0], 0));
                hm9Var.Q.setTranslationY(ol.V1(hm9Var.J, hm9Var.H[1] - hm9Var.I[1], 0));
                hm9Var.P.invalidate();
                break;
            default:
                hm9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm9Var.c0();
                break;
        }
    }
}
