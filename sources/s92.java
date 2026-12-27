// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s92 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na2 b;

    public /* synthetic */ s92(na2 na2Var, byte b) {
        this.a = b;
        this.b = na2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        na2 na2Var = this.b;
        switch (b) {
            case 0:
                na2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                na2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
