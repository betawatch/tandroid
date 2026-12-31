// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sc3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad3 b;

    public /* synthetic */ sc3(ad3 ad3Var, rc9 rc9Var, byte b) {
        this.a = b;
        this.b = ad3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ad3 ad3Var = this.b;
        switch (b) {
            case 0:
                ad3Var.Q();
                break;
            default:
                ad3Var.M();
                break;
        }
    }
}
