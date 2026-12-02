// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rrc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ src b;

    public /* synthetic */ rrc(src srcVar, byte b) {
        this.a = b;
        this.b = srcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        src srcVar = this.b;
        switch (b) {
            case 0:
                srcVar.getClass();
                srcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srcVar.a(srcVar.S, srcVar.T);
                break;
            default:
                srcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srcVar.invalidate();
                break;
        }
    }
}
