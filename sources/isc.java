// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class isc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytc b;

    public /* synthetic */ isc(ytc ytcVar, byte b) {
        this.a = b;
        this.b = ytcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                ytcVar.P0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ytcVar.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ytcVar.X0();
                break;
        }
    }
}
