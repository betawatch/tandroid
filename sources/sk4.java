// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk4 b;

    public /* synthetic */ sk4(zk4 zk4Var, byte b) {
        this.a = b;
        this.b = zk4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zk4 zk4Var = this.b;
        switch (b) {
            case 0:
                zk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk4Var.invalidate();
                break;
            default:
                zk4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk4Var.invalidate();
                break;
        }
    }
}
