// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d92 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y92 b;

    public /* synthetic */ d92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                y92Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
