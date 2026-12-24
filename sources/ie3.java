// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
