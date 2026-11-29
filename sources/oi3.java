// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ oi3(bl3 bl3Var, float f, byte b) {
        this.a = b;
        this.b = bl3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.f4(f, valueAnimator);
                break;
            default:
                bl3Var.T3(f, valueAnimator);
                break;
        }
    }
}
