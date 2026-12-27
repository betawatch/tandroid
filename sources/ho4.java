// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;

    public /* synthetic */ ho4(po4 po4Var, byte b) {
        this.a = b;
        this.b = po4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                po4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po4Var.invalidate();
                break;
            default:
                po4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po4Var.invalidate();
                break;
        }
    }
}
