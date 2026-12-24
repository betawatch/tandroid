// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q92 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ q92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u92Var.invalidate();
                break;
            default:
                u92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u92Var.invalidate();
                break;
        }
    }
}
