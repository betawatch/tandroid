// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ouc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    public /* synthetic */ ouc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                dwcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                dwcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dwcVar.b1();
                break;
        }
    }
}
