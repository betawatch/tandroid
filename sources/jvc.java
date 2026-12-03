// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
