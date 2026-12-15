// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kbc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mbc b;

    public /* synthetic */ kbc(mbc mbcVar, byte b) {
        this.a = b;
        this.b = mbcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mbc mbcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = mbcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                break;
            default:
                mbcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mbcVar.h();
                break;
        }
    }
}
