// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta b;
    public final /* synthetic */ ma3 c;

    public /* synthetic */ sa(ta taVar, ma3 ma3Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = ma3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ma3 ma3Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ma3Var.invalidate();
                break;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ma3Var.invalidate();
                break;
        }
    }
}
