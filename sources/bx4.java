// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bx4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn0 b;

    public /* synthetic */ bx4(kn0 kn0Var, byte b) {
        this.a = b;
        this.b = kn0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kn0 kn0Var = this.b;
        switch (b) {
            case 0:
                ((mx4) kn0Var.c).invalidate();
                break;
            default:
                ((mx4) kn0Var.c).invalidate();
                break;
        }
    }
}
