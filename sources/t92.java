// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t92 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa2 b;

    public /* synthetic */ t92(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                oa2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
