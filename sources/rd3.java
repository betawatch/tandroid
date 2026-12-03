// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd3 b;

    public /* synthetic */ rd3(zd3 zd3Var, pd9 pd9Var, byte b) {
        this.a = b;
        this.b = zd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.Q();
                break;
            default:
                zd3Var.M();
                break;
        }
    }
}
