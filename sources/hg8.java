// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg8 b;

    public /* synthetic */ hg8(jg8 jg8Var, byte b) {
        this.a = b;
        this.b = jg8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 0:
                jg8Var.getClass();
                jg8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg8Var.invalidate();
                break;
            default:
                jg8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg8Var.invalidate();
                break;
        }
    }
}
