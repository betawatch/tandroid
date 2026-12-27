// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i92 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ i92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                m92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m92Var.invalidate();
                break;
            default:
                m92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m92Var.invalidate();
                break;
        }
    }
}
