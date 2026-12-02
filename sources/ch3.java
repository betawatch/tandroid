// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh3 b;

    public /* synthetic */ ch3(mh3 mh3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
            case 1:
                mh3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
            default:
                mh3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
        }
    }
}
