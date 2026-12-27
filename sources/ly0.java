// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ ly0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                nz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nz0Var.h();
                break;
            default:
                nz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
