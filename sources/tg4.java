// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah4 b;

    public /* synthetic */ tg4(ah4 ah4Var, byte b) {
        this.a = b;
        this.b = ah4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ah4 ah4Var = this.b;
        switch (b) {
            case 0:
                ah4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah4Var.invalidate();
                break;
            default:
                ah4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah4Var.invalidate();
                break;
        }
    }
}
