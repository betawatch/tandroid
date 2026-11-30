// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo4 b;

    public /* synthetic */ ho4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jo4 jo4Var = this.b;
        switch (b) {
            case 0:
                jo4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jo4Var.invalidate();
                break;
            case 1:
                jo4Var.getClass();
                jo4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jo4Var.invalidate();
                break;
            default:
                jo4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jo4Var.invalidate();
                break;
        }
    }
}
