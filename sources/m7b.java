// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7b b;

    public /* synthetic */ m7b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7bVar.invalidate();
                break;
            case 1:
                p7bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                p7bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7bVar.invalidate();
                break;
        }
    }
}
