// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class be3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je3 b;

    public /* synthetic */ be3(je3 je3Var, ig9 ig9Var, byte b) {
        this.a = b;
        this.b = je3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        je3 je3Var = this.b;
        switch (b) {
            case 0:
                je3Var.Q();
                break;
            default:
                je3Var.M();
                break;
        }
    }
}
