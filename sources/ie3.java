// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe3 b;

    public /* synthetic */ ie3(qe3 qe3Var, cj9 cj9Var, byte b) {
        this.a = b;
        this.b = qe3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qe3 qe3Var = this.b;
        switch (b) {
            case 0:
                qe3Var.Q();
                break;
            default:
                qe3Var.M();
                break;
        }
    }
}
