// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class jh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh3 b;

    public /* synthetic */ jh3(rh3 rh3Var, vo9 vo9Var, byte b) {
        this.a = b;
        this.b = rh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rh3 rh3Var = this.b;
        switch (b) {
            case 0:
                rh3Var.Q();
                break;
            default:
                rh3Var.M();
                break;
        }
    }
}
