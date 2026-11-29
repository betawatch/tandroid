// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class su4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn0 b;

    public /* synthetic */ su4(cn0 cn0Var, byte b) {
        this.a = b;
        this.b = cn0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cn0 cn0Var = this.b;
        switch (b) {
            case 0:
                ((cv4) cn0Var.c).invalidate();
                break;
            default:
                ((cv4) cn0Var.c).invalidate();
                break;
        }
    }
}
