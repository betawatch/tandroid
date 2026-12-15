// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class obc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbc b;

    public /* synthetic */ obc(qbc qbcVar, byte b) {
        this.a = b;
        this.b = qbcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qbc qbcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = qbcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                break;
            default:
                qbcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qbcVar.h();
                break;
        }
    }
}
