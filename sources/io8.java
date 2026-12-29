// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class io8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko8 b;

    public /* synthetic */ io8(ko8 ko8Var, byte b) {
        this.a = b;
        this.b = ko8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ko8 ko8Var = this.b;
        switch (b) {
            case 0:
                ko8Var.getClass();
                ko8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko8Var.invalidate();
                break;
            default:
                ko8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko8Var.invalidate();
                break;
        }
    }
}
