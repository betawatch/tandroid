// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ddb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ ddb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                jebVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                jebVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                jebVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                jebVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                jebVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.m();
                jebVar.r.invalidate();
                jebVar.n.invalidate();
                break;
        }
    }
}
