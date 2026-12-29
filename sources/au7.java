// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class au7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;

    public /* synthetic */ au7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xu7Var.m2();
                break;
            default:
                xu7Var.v1();
                break;
        }
    }
}
