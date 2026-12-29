// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o72 b;

    public /* synthetic */ k72(o72 o72Var, byte b) {
        this.a = b;
        this.b = o72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o72 o72Var = this.b;
        switch (b) {
            case 0:
                o72Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o72Var.invalidate();
                break;
            default:
                o72Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o72Var.invalidate();
                break;
        }
    }
}
