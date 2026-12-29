// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class it8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt8 b;

    public /* synthetic */ it8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                lt8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.c(true);
                break;
            default:
                lt8Var.getClass();
                lt8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.c(true);
                break;
        }
    }
}
