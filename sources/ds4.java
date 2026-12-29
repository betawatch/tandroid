// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs4 b;

    public /* synthetic */ ds4(fs4 fs4Var, byte b) {
        this.a = b;
        this.b = fs4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fs4 fs4Var = this.b;
        switch (b) {
            case 0:
                fs4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs4Var.invalidate();
                break;
            case 1:
                fs4Var.getClass();
                fs4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fs4Var.invalidate();
                break;
            default:
                fs4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs4Var.invalidate();
                break;
        }
    }
}
