// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jvc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywc b;

    public /* synthetic */ jvc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ywcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.b1();
                break;
        }
    }
}
