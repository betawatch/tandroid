// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s25 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo0 b;

    public /* synthetic */ s25(yo0 yo0Var, byte b) {
        this.a = b;
        this.b = yo0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yo0 yo0Var = this.b;
        switch (b) {
            case 0:
                ((c35) yo0Var.c).invalidate();
                break;
            default:
                ((c35) yo0Var.c).invalidate();
                break;
        }
    }
}
