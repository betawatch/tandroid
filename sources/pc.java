// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc b;

    public /* synthetic */ pc(uc ucVar, byte b) {
        this.a = b;
        this.b = ucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uc ucVar = this.b;
        switch (b) {
            case 0:
                ucVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucVar.invalidate();
                break;
            case 1:
                ucVar.f(valueAnimator);
                break;
            case 2:
                ucVar.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                ucVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
