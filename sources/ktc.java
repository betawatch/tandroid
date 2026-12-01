// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ktc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtc b;

    public /* synthetic */ ktc(mtc mtcVar, byte b) {
        this.a = b;
        this.b = mtcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        mtc mtcVar = this.b;
        switch (b) {
            case 0:
                mtcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtcVar.k.invalidate();
                if (mtcVar.n > 1.0f && mtcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    mtcVar.r = ofInt;
                    ofInt.addUpdateListener(new ktc(mtcVar, b2));
                    mtcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    mtcVar.r.start();
                    break;
                }
                break;
            case 1:
                mtcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mtcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (mtcVar.i <= mtcVar.o / 2) {
                    intValue = -intValue;
                }
                mtcVar.p = intValue;
                mtcVar.k.invalidate();
                break;
        }
    }
}
