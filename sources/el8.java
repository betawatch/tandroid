// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl8 b;

    public /* synthetic */ el8(hl8 hl8Var, byte b) {
        this.a = b;
        this.b = hl8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hl8 hl8Var = this.b;
        switch (b) {
            case 0:
                hl8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl8Var.c(true);
                break;
            default:
                hl8Var.getClass();
                hl8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl8Var.c(true);
                break;
        }
    }
}
