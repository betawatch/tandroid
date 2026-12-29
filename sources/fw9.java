// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw9 b;

    public /* synthetic */ fw9(iw9 iw9Var, byte b) {
        this.a = b;
        this.b = iw9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iw9 iw9Var = this.b;
        switch (b) {
            case 0:
                iw9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iw9Var.g();
                break;
            default:
                iw9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iw9Var.g();
                break;
        }
    }
}
