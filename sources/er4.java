// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr4 b;

    public /* synthetic */ er4(gr4 gr4Var, byte b) {
        this.a = b;
        this.b = gr4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gr4 gr4Var = this.b;
        switch (b) {
            case 0:
                gr4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr4Var.invalidate();
                break;
            case 1:
                gr4Var.getClass();
                gr4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                gr4Var.invalidate();
                break;
            default:
                gr4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr4Var.invalidate();
                break;
        }
    }
}
