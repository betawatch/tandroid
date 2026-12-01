// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi8 b;

    public /* synthetic */ ti8(vi8 vi8Var, byte b) {
        this.a = b;
        this.b = vi8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vi8 vi8Var = this.b;
        switch (b) {
            case 0:
                vi8Var.getClass();
                vi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi8Var.invalidate();
                break;
            default:
                vi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi8Var.invalidate();
                break;
        }
    }
}
