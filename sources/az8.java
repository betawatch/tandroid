// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz8 b;

    public /* synthetic */ az8(dz8 dz8Var, byte b) {
        this.a = b;
        this.b = dz8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dz8 dz8Var = this.b;
        switch (b) {
            case 0:
                dz8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz8Var.c(true);
                break;
            default:
                dz8Var.getClass();
                dz8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz8Var.c(true);
                break;
        }
    }
}
