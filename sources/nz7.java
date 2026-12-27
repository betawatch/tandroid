// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;

    public /* synthetic */ nz7(k08 k08Var, byte b) {
        this.a = b;
        this.b = k08Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                k08Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k08Var.m2();
                break;
            default:
                k08Var.v1();
                break;
        }
    }
}
