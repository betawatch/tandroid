// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class exf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fxf b;

    public /* synthetic */ exf(fxf fxfVar, byte b) {
        this.a = b;
        this.b = fxfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        fxf fxfVar = this.b;
        switch (b) {
            case 0:
                fxfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxfVar.k.invalidate();
                if (fxfVar.n > 1.0f && fxfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pm.M(12.0f), 0);
                    fxfVar.r = ofInt;
                    ofInt.addUpdateListener(new exf(fxfVar, b2));
                    fxfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    fxfVar.r.start();
                    break;
                }
                break;
            case 1:
                fxfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxfVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (fxfVar.i <= fxfVar.o / 2) {
                    intValue = -intValue;
                }
                fxfVar.p = intValue;
                fxfVar.k.invalidate();
                break;
        }
    }
}
