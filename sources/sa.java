// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta b;
    public final /* synthetic */ ea3 c;

    public /* synthetic */ sa(ta taVar, ea3 ea3Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = ea3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ea3 ea3Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ea3Var.invalidate();
                break;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ea3Var.invalidate();
                break;
        }
    }
}
